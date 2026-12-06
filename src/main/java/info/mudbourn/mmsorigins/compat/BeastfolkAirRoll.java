package info.mudbourn.mmsorigins.compat;

import info.mudbourn.mmscombat.roll.RollTuning;
import info.mudbourn.mmsorigins.MmsOriginsPowers;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

// Charges a beastfolk 30% more roll hunger the first time a roll leaves the ground.
public final class BeastfolkAirRoll {

    private static final float EXTRA_SHARE = 0.3F;
    private static final Set<UUID> PENDING = ConcurrentHashMap.newKeySet();

    private BeastfolkAirRoll() {
    }

    public static void register() {
        RollTuning.addStartHook(player -> {
            if (MmsOriginsPowers.holds(player, MmsOriginsPowers.BEAST_TONGUE)) {
                PENDING.add(player.getUUID());
            }
        });
        ServerTickEvents.END_SERVER_TICK.register(BeastfolkAirRoll::tick);
    }

    private static void tick(MinecraftServer server) {
        Iterator<UUID> it = PENDING.iterator();
        while (it.hasNext()) {
            ServerPlayer player = server.getPlayerList().getPlayer(it.next());
            if (player == null || !RollTuning.rolling(player)) {
                it.remove();
            } else if (!player.onGround()) {
                player.causeFoodExhaustion(RollTuning.exhaustOnRoll() * EXTRA_SHARE);
                it.remove();
            }
        }
    }
}
