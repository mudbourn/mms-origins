package info.mudbourn.mmsorigins.mixin.combatroll;

import info.mudbourn.mmsorigins.client.GroundRoll;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class GroundRollJumpMixin {

    @Inject(
        method = "jumpFromGround",
        at = @At("HEAD"),
        cancellable = true)
    private void mmsOrigins$noRollJump(CallbackInfo ci) {
        if ((Object) this instanceof LocalPlayer player && GroundRoll.holdsDown(player)) {
            ci.cancel();
        }
    }
}
