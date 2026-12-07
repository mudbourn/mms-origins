package info.mudbourn.mmsorigins.compat;

import info.mudbourn.mmscombat.roll.RollTuning;
import info.mudbourn.mmsorigins.MmsOriginsPowers;
import info.mudbourn.mmsorigins.fur.FurResolver;
import info.mudbourn.mmsorigins.sound.MmsSounds;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;

public final class BeastfolkAirRoll {

    private static final float EXTRA_SHARE = 0.3F;
    private static final Identifier FOX_TAIL = Identifier.fromNamespaceAndPath(
        "mms_origins",
        "beastfolk_tail_fox");

    private BeastfolkAirRoll() {
    }

    public static void register() {
        RollTuning.addStartHook(BeastfolkAirRoll::lunge);
    }

    private static void lunge(ServerPlayer player) {
        if (player.onGround() || !MmsOriginsPowers.holds(player, MmsOriginsPowers.BEAST_TONGUE)) {
            return;
        }
        player.causeFoodExhaustion(RollTuning.exhaustOnRoll() * EXTRA_SHARE);
        player.level().playSound(
            null,
            player,
            FOX_TAIL.equals(FurResolver.tailOption(player))
                ? MmsSounds.BEASTFOLK_FOX_LUNGE
                : MmsSounds.BEASTFOLK_WOLF_LUNGE,
            SoundSource.PLAYERS,
            1.0F,
            1.0F);
    }
}
