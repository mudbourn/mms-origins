package info.mudbourn.mmsorigins.power.action;

import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import java.util.UUID;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Phantom;
import org.jspecify.annotations.Nullable;

/**
 * Summons phantoms above the caster that serve it: each is tagged with its summoner, so it takes up
 * the summoner's fights and never turns on the summoner or the summoner's allies.
 */
public final class SummonPhantomsAction {

    public static final String SUMMONED_TAG = "mms_origins.summoned";
    private static final String OWNER_TAG_PREFIX = "mms_origins.phantom_owner.";
    private static final double HEIGHT = 3.0;
    private static final double SPREAD = 1.0;

    private SummonPhantomsAction() {
    }

    public static SerializableData data() {
        return new SerializableData()
            .add("count", SerializableDataTypes.INT, 2);
    }

    public static void action(SerializableData.Instance data, Entity entity) {
        if (!(entity instanceof LivingEntity owner) || !(entity.level() instanceof ServerLevel level)) {
            return;
        }
        int count = data.getInt("count");
        for (int i = 0; i < count; i++) {
            Phantom phantom = EntityTypes.PHANTOM.create(level, EntitySpawnReason.MOB_SUMMONED);
            if (phantom == null) {
                continue;
            }
            double angle = Math.PI * 2.0 * i / Math.max(1, count);
            phantom.snapTo(
                owner.getX() + Math.cos(angle) * SPREAD,
                owner.getY() + HEIGHT,
                owner.getZ() + Math.sin(angle) * SPREAD,
                owner.getYRot(),
                0.0f);
            phantom.addTag(SUMMONED_TAG);
            phantom.addTag(OWNER_TAG_PREFIX + owner.getUUID());
            if (owner instanceof Mob mob && mob.getTarget() != null) {
                phantom.setTarget(mob.getTarget());
            }
            level.addFreshEntity(phantom);
        }
    }

    // The summoner a phantom serves, or null for a wild phantom or one whose summoner is not loaded here.
    public static @Nullable LivingEntity ownerOf(Phantom phantom) {
        UUID owner = ownerId(phantom);
        if (owner == null || !(phantom.level() instanceof ServerLevel level)) {
            return null;
        }
        return level.getEntity(owner) instanceof LivingEntity living ? living : null;
    }

    public static @Nullable UUID ownerId(Entity entity) {
        for (String tag : entity.entityTags()) {
            if (tag.startsWith(OWNER_TAG_PREFIX)) {
                try {
                    return UUID.fromString(tag.substring(OWNER_TAG_PREFIX.length()));
                } catch (IllegalArgumentException e) {
                    return null;
                }
            }
        }
        return null;
    }
}
