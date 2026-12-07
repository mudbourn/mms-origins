package info.mudbourn.mmsorigins.mixin.combatroll;

import info.mudbourn.mmsorigins.client.GroundRoll;
import net.combat_roll.internals.RollManager;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RollManager.class, remap = false)
public abstract class GroundRollStartMixin {

    @Inject(
        method = "onRoll",
        at = @At("HEAD"))
    private void mmsOrigins$markGroundRoll(LocalPlayer player, CallbackInfo ci) {
        GroundRoll.start(
            player,
            RollManager.rollDuration());
    }
}
