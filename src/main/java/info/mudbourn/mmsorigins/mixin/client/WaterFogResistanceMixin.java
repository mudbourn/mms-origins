package info.mudbourn.mmsorigins.mixin.client;

import info.mudbourn.mmsorigins.effect.MmsMobEffects;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.WaterFogEnvironment;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WaterFogEnvironment.class)
public class WaterFogResistanceMixin {

    private static final float FOG_SCALE = 1.75F;

    @Inject(
        method = "setupFog",
        at = @At("RETURN"))
    private static void mmsOrigins$clearWaterFog(
            FogData data,
            Camera camera,
            ClientLevel level,
            float renderDistance,
            DeltaTracker deltaTracker,
            CallbackInfo ci) {
        if (camera.entity() instanceof LivingEntity entity && entity.hasEffect(MmsMobEffects.WATER_RESISTANCE)) {
            data.environmentalStart *= FOG_SCALE;
            data.environmentalEnd *= FOG_SCALE;
            data.skyEnd = data.environmentalEnd;
            data.cloudEnd = data.environmentalEnd;
        }
    }
}
