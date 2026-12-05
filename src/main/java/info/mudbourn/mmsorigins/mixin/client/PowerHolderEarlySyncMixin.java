package info.mudbourn.mmsorigins.mixin.client;

import io.github.apace100.apoli.component.PowerHolderComponentImpl;
import io.github.apace100.apoli.power.PowerTypeRegistry;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.storage.ValueInput;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PowerHolderComponentImpl.class, remap = false)
public abstract class PowerHolderEarlySyncMixin {

    @Shadow
    @Final
    private LivingEntity owner;

    @Inject(method = "readData", at = @At("HEAD"), cancellable = true)
    private void mmsOrigins$waitForPowerTypes(ValueInput input, CallbackInfo ci) {
        if (owner.level().isClientSide() && PowerTypeRegistry.size() == 0) {
            ci.cancel();
        }
    }
}
