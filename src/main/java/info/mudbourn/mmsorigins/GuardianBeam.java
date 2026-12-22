package info.mudbourn.mmsorigins;

import info.mudbourn.mmsorigins.network.GuardianBeamPayload;
import info.mudbourn.mmsorigins.power.action.ShulkerBulletAction;
import info.mudbourn.mmsorigins.sound.MmsSounds;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Server side of the fishman guardian beam: target lock, charge and release.
 *
 * <p>Each held tick of the beam power calls {@link #channel}. The first call locks
 * the closest creature in the caster's sight, like a guardian picking its prey, and
 * the beam then charges on that creature while it stays alive, in range and in
 * sight. A full charge strikes it once; letting go, losing the target or breaking
 * sight drops the beam. Half a second later the strike arcs once, weaker, to enemies that were close to the target. Clients are told when a beam starts and stops so they can
 * draw it with the guardian's own renderer.
 */
public final class GuardianBeam {

    /** Beam damage type, tagged to bypass armor and enchantments. */
    public static final ResourceKey<DamageType> DAMAGE_TYPE = ResourceKey.create(
        Registries.DAMAGE_TYPE,
        Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "guardian_beam"));

    private static final int RELEASE_GRACE_TICKS = 2;
    private static final double CHAIN_RADIUS = 3.0;
    private static final double CHAIN_PARTICLES_PER_BLOCK = 3.0;
    private static final int CHAIN_DELAY_TICKS = 10;
    private static final float CHAIN_DAMAGE_FACTOR = 0.75F;
    private static final List<PendingChain> CHAINS = new ArrayList<>();
    private static final Map<UUID, Channel> CHANNELS = new HashMap<>();

    private GuardianBeam() {
    }

    public static void register() {
        PayloadTypeRegistry.clientboundPlay().register(GuardianBeamPayload.TYPE, GuardianBeamPayload.CODEC);
        ServerTickEvents.END_SERVER_TICK.register(GuardianBeam::releaseLetGo);
        ServerTickEvents.END_SERVER_TICK.register(GuardianBeam::fireChains);
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> stop(handler.getPlayer()));
    }

    /** Advances the caster's beam by one held tick, running {@code onFire} when it strikes. */
    public static void channel(LivingEntity caster, double range, double coneDegrees, int chargeTicks,
                               float damage, Consumer<Entity> onFire) {
        if (!(caster.level() instanceof ServerLevel level)) {
            return;
        }
        Channel channel = CHANNELS.get(caster.getUUID());
        if (channel != null && !holds(caster, level, channel, range)) {
            stop(caster);
            channel = null;
        }
        if (channel == null) {
            LivingEntity target = ShulkerBulletAction.findTarget(caster, level, range, coneDegrees);
            if (target == null) {
                return;
            }
            channel = new Channel(caster, target.getId());
            CHANNELS.put(caster.getUUID(), channel);
            broadcast(caster, new GuardianBeamPayload(caster.getId(), target.getId(), chargeTicks));
            level.playSound(
                null,
                caster,
                MmsSounds.FISHMAN_BEAM,
                SoundSource.PLAYERS,
                1.0F,
                1.0F);
        }
        channel.lastHeld = level.getServer().getTickCount();
        if (++channel.ticks < chargeTicks) {
            return;
        }
        if (level.getEntity(channel.targetId) instanceof LivingEntity target) {
            DamageSource source = new DamageSource(
                level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DAMAGE_TYPE),
                caster,
                caster);
            target.hurtServer(level, source, damage);
            chain(caster, level, target, source, damage);
        }
        if (onFire != null) {
            onFire.accept(caster);
        }
        stop(caster);
    }

    /** Picks the enemies within {@link #CHAIN_RADIUS} of the target that the strike arcs to after {@link #CHAIN_DELAY_TICKS}. */
    private static void chain(LivingEntity caster, ServerLevel level, LivingEntity target, DamageSource source, float damage) {
        AABB area = target.getBoundingBox().inflate(CHAIN_RADIUS);
        List<Integer> victims = level.getEntitiesOfClass(LivingEntity.class, area, other -> isChainVictim(caster, target, other))
            .stream()
            .map(Entity::getId)
            .toList();
        if (victims.isEmpty()) {
            return;
        }
        CHAINS.add(new PendingChain(
            level,
            target.getId(),
            target.getEyePosition(),
            victims,
            source,
            damage * CHAIN_DAMAGE_FACTOR,
            level.getServer().getTickCount() + CHAIN_DELAY_TICKS));
    }

    private static void fireChains(MinecraftServer server) {
        Iterator<PendingChain> chains = CHAINS.iterator();
        while (chains.hasNext()) {
            PendingChain chain = chains.next();
            if (server.getTickCount() < chain.fireTick()) {
                continue;
            }
            chains.remove();
            ServerLevel level = chain.level();
            Vec3 from = level.getEntity(chain.targetId()) instanceof LivingEntity target && target.isAlive()
                ? target.getEyePosition()
                : chain.origin();
            for (int id : chain.victimIds()) {
                if (level.getEntity(id) instanceof LivingEntity victim && victim.isAlive()) {
                    arc(level, from, victim);
                    victim.hurtServer(level, chain.source(), chain.damage());
                }
            }
        }
    }

    private static void arc(ServerLevel level, Vec3 from, LivingEntity victim) {
        Vec3 step = victim.getEyePosition().subtract(from);
        int points = Math.max(1, (int) Math.ceil(step.length() * CHAIN_PARTICLES_PER_BLOCK));
        for (int i = 0; i <= points; i++) {
            Vec3 at = from.add(step.scale((double) i / points));
            level.sendParticles(ParticleTypes.GLOW, at.x, at.y, at.z, 1, 0.0, 0.0, 0.0, 0.0);
        }
        level.playSound(
            null,
            victim,
            MmsSounds.FISHMAN_BEAM_CHAIN,
            SoundSource.PLAYERS,
            0.6F,
            1.4F);
    }

    private static boolean isChainVictim(LivingEntity caster, LivingEntity target, LivingEntity other) {
        if (other == target
            || other.distanceTo(target) > CHAIN_RADIUS
            || !ShulkerBulletAction.isCandidate(caster, other)
            || !target.hasLineOfSight(other)) {
            return false;
        }
        return other instanceof Enemy || other instanceof Mob mob && mob.getTarget() == caster;
    }

    private static boolean holds(LivingEntity caster, ServerLevel level, Channel channel, double range) {
        return level.getEntity(channel.targetId) instanceof LivingEntity target
            && ShulkerBulletAction.isCandidate(caster, target)
            && target.distanceTo(caster) <= range;
    }

    private static void releaseLetGo(MinecraftServer server) {
        Iterator<Map.Entry<UUID, Channel>> channels = CHANNELS.entrySet().iterator();
        while (channels.hasNext()) {
            Map.Entry<UUID, Channel> entry = channels.next();
            if (server.getTickCount() - entry.getValue().lastHeld <= RELEASE_GRACE_TICKS) {
                continue;
            }
            channels.remove();
            LivingEntity caster = entry.getValue().caster;
            broadcast(caster, new GuardianBeamPayload(caster.getId(), GuardianBeamPayload.NONE, 0));
        }
    }

    private static void stop(LivingEntity caster) {
        if (CHANNELS.remove(caster.getUUID()) != null) {
            broadcast(caster, new GuardianBeamPayload(caster.getId(), GuardianBeamPayload.NONE, 0));
        }
    }

    private static void broadcast(LivingEntity caster, GuardianBeamPayload payload) {
        if (caster instanceof ServerPlayer self) {
            ServerPlayNetworking.send(self, payload);
        }
        for (ServerPlayer watcher : PlayerLookup.tracking(caster)) {
            if (watcher != caster) {
                ServerPlayNetworking.send(watcher, payload);
            }
        }
    }

    private record PendingChain(
        ServerLevel level,
        int targetId,
        Vec3 origin,
        List<Integer> victimIds,
        DamageSource source,
        float damage,
        int fireTick
    ) {
    }

    private static final class Channel {

        private final LivingEntity caster;
        private final int targetId;
        private int ticks;
        private int lastHeld;

        private Channel(LivingEntity caster, int targetId) {
            this.caster = caster;
            this.targetId = targetId;
        }
    }
}
