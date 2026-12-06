package info.mudbourn.mmsorigins.mixin.appleskin;

import info.mudbourn.mmsorigins.client.HungerSkin;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import squeek.appleskin.helpers.TextureHelper;

@Mixin(value = TextureHelper.class, remap = false)
public abstract class AppleSkinFoodTextureMixin {

    @Inject(
        method = "getFoodTexture",
        at = @At("RETURN"),
        cancellable = true)
    private static void mmsOrigins$skinFood(
            boolean hunger,
            TextureHelper.FoodType type,
            CallbackInfoReturnable<Identifier> cir) {
        cir.setReturnValue(HungerSkin.food(cir.getReturnValue()));
    }
}
