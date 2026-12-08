package info.mudbourn.mmsorigins.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import info.mudbourn.mmsorigins.effect.MmsMobEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class WaterResistanceDodgeMixin {

    @WrapOperation(
        method = "aiStep",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;isSensitiveToWater()Z",
            ordinal = 0))
    private boolean mmsOrigins$resistWaterSensitivity(LivingEntity entity, Operation<Boolean> original) {
        return !entity.hasEffect(MmsMobEffects.WATER_RESISTANCE) && original.call(entity);
    }

    @Inject(
        method = "hurtServer",
        at = @At("HEAD"),
        cancellable = true)
    private void mmsOrigins$resistWaterDamage(
            ServerLevel level,
            DamageSource source,
            float amount,
            CallbackInfoReturnable<Boolean> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (source.getMsgId().equals("hurt_by_water") && entity.hasEffect(MmsMobEffects.WATER_RESISTANCE)) {
            cir.setReturnValue(false);
        }
    }
}
