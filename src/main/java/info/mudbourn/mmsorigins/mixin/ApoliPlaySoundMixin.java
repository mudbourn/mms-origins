package info.mudbourn.mmsorigins.mixin;

import io.github.apace100.apoli.power.factory.action.EntityActions;
import io.github.apace100.calio.data.SerializableData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityActions.class)
public abstract class ApoliPlaySoundMixin {

    @Redirect(
        method = "lambda$register$3",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/Entity;DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"))
    private static void mmsOrigins$attachSound(
            Level level,
            Entity except,
            double x,
            double y,
            double z,
            SoundEvent sound,
            SoundSource source,
            float volume,
            float pitch,
            SerializableData.Instance data,
            Entity entity) {
        level.playSound(
            except,
            entity,
            sound,
            source,
            volume,
            pitch);
    }
}
