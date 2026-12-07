package info.mudbourn.mmsorigins.client;

import info.mudbourn.mmsorigins.MmsOriginsPowers;
import net.combat_roll.CombatRollMod;
import net.combat_roll.config.ServerConfig;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public final class AirRollGate {

    private static ServerConfig seen;
    private static boolean base;

    private AirRollGate() {
    }

    public static void register() {
        ClientTickEvents.START_CLIENT_TICK.register(AirRollGate::tick);
    }

    private static void tick(Minecraft client) {
        ServerConfig config = CombatRollMod.config;
        if (config == null) {
            return;
        }
        if (config != seen) {
            seen = config;
            base = config.allow_rolling_while_airborn;
        }
        config.allow_rolling_while_airborn = base
            || client.player != null
                && MmsOriginsPowers.holds(
                    client.player,
                    MmsOriginsPowers.BEAST_TONGUE);
    }
}
