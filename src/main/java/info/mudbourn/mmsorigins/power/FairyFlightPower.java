package info.mudbourn.mmsorigins.power;

import net.minecraft.server.level.ServerPlayer;
import info.mudbourn.mmsorigins.OriginAdvancements;
import info.mudbourn.mmsorigins.MmsOriginsPowers;
import io.github.apace100.apoli.power.Power;
import io.github.apace100.apoli.power.PowerType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Player;

public final class FairyFlightPower extends Power implements SurgingFlight {

    private static final int REQUIRED_FOOD_LEVEL = 6;
    private static final float EXHAUSTION_PER_FLYING_TICK = 1.0E-4F;
    private static final float FAINT_HEALTH_THRESHOLD = 6.0F;
    private static final float NORMAL_FLYING_SPEED = 0.05F;
    private static final float FAINT_FLYING_SPEED = 0.025F;
    private static final float HOMELAND_SPEED_MULTIPLIER = 1.5F;

    private static final TagKey<Biome> HOMELAND_BIOMES =
        TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mms_origins", "fairy_homeland"));

    private static final int TOP_SPEED_TICKS = FIRST_RAMP_TICKS + HOLD_TICKS + SECOND_RAMP_TICKS;

    private int surgeTicks;

    public FairyFlightPower(PowerType<?> type, LivingEntity entity) {
        super(type, entity);
        this.setTicking(true);
    }

    @Override
    public void tick() {
        if (entity instanceof FlyingMob mob) {
            if (!entity.level().isClientSide()) {
                tickMob(mob);
            }
            return;
        }
        if (!(entity instanceof Player player)) {
            return;
        }
        if (player.isCreative() || player.isSpectator() || player.level().isClientSide()) {
            return;
        }
        Abilities abilities = player.getAbilities();
        if (allowed(player)) {
            abilities.setFlyingSpeed(cruiseSpeed(player));
            if (!abilities.mayfly) {
                abilities.mayfly = true;
                player.onUpdateAbilities();
            }
            if (abilities.flying) {
                player.getFoodData().addExhaustion(EXHAUSTION_PER_FLYING_TICK);
            }

            trackSurge(player);
        } else {
            revoke(player);
        }
    }

    @Override
    public void onLost() {
        if (!(entity instanceof Player player)) {
            return;
        }
        if (player.isCreative() || player.isSpectator()) {
            return;
        }
        revoke(player);
    }

    @Override
    public boolean allowed(LivingEntity entity) {
        return !MmsOriginsPowers.downed(entity) && isActive() && SurgingFlight.foodLevel(entity) >= REQUIRED_FOOD_LEVEL;
    }

    @Override
    public float cruiseSpeed(LivingEntity entity) {
        float speed = entity.getHealth() <= FAINT_HEALTH_THRESHOLD ? FAINT_FLYING_SPEED : NORMAL_FLYING_SPEED;
        return inHomeland(entity) ? speed * HOMELAND_SPEED_MULTIPLIER : speed;
    }

    private void trackSurge(Player player) {
        this.surgeTicks = player.getAbilities().flying && surging(player) ? this.surgeTicks + 1 : 0;

        if (this.surgeTicks == TOP_SPEED_TICKS && player instanceof ServerPlayer flier) {
            OriginAdvancements.FAIRY_TOP_SPEED.grant(flier);
        }
    }

    private void tickMob(FlyingMob mob) {
        if (!allowed(entity)) {
            mob.setFlying(false);
        } else if (mob.flying()) {
            mob.exhaust(EXHAUSTION_PER_FLYING_TICK);
        }
    }

    private static void revoke(Player player) {
        Abilities abilities = player.getAbilities();
        if (abilities.mayfly || abilities.flying) {
            abilities.mayfly = false;
            abilities.flying = false;
            abilities.setFlyingSpeed(NORMAL_FLYING_SPEED);
            player.onUpdateAbilities();
        }
    }

    private static boolean inHomeland(LivingEntity entity) {
        return entity.level().getBiome(entity.blockPosition()).is(HOMELAND_BIOMES);
    }
}
