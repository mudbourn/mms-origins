package info.mudbourn.mmsorigins.mixin.client;

import io.github.apace100.origins.component.PlayerOriginComponent;
import io.github.apace100.origins.origin.OriginLayers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PlayerOriginComponent.class, remap = false)
public abstract class OriginEarlySyncMixin {

    @Shadow
    private Player player;

    @Inject(method = "readData", at = @At("HEAD"), cancellable = true)
    private void mmsOrigins$waitForLayers(ValueInput input, CallbackInfo ci) {
        if (player.level().isClientSide() && OriginLayers.size() == 0) {
            ci.cancel();
        }
    }
}
