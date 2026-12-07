package info.mudbourn.mmsorigins.client;

import info.mudbourn.mmsorigins.MmsOriginsPowers;
import net.minecraft.client.player.LocalPlayer;

public final class GroundRoll {

    private static int until = -1;

    private GroundRoll() {
    }

    public static void start(LocalPlayer player, int ticks) {
        until = player.onGround() && MmsOriginsPowers.holds(player, MmsOriginsPowers.BEAST_TONGUE)
            ? player.tickCount + ticks
            : -1;
    }

    public static boolean holdsDown(LocalPlayer player) {
        return player.tickCount < until;
    }
}
