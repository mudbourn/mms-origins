package info.mudbourn.mmsorigins;

import net.minecraft.server.level.ServerPlayer;
import io.github.apace100.calio.data.SerializableData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class FairyBlessing {

    private static final double RADIUS = 12.0;

    public static final int FAIRIES_FOR_FULL_BLESSING = 3;

    public static float strength(Entity entity) {
        double radiusSqr = RADIUS * RADIUS;
        int fairies = 0;
        for (Player player : entity.level().players()) {
            if (player == entity || !player.isAlive() || player.isSpectator()) {
                continue;
            }
            if (player.distanceToSqr(entity) <= radiusSqr && MmsOriginsPowers.FAIRY_BLESSING.isActive(player)) {
                fairies++;
            }
        }
        return Math.min(1.0F, fairies / (float) FAIRIES_FOR_FULL_BLESSING);
    }

    public static boolean condition(SerializableData.Instance data, Entity entity) {
        if (entity.getRandom().nextFloat() >= strength(entity)) return false;

        creditFairies(entity);

        return true;
    }

    private static void creditFairies(Entity blessed) {
        for (Player player : blessed.level().players()) {
            if (player == blessed || player.distanceToSqr(blessed) > RADIUS * RADIUS) continue;

            if (player instanceof ServerPlayer fairy && MmsOriginsPowers.FAIRY_BLESSING.isActive(fairy)) {
                OriginAdvancements.FAIRY_BLESSING.grant(fairy);
            }
        }
    }

    private FairyBlessing() {}
}
