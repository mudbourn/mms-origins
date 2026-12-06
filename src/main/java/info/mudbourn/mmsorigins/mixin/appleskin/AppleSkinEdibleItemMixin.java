package info.mudbourn.mmsorigins.mixin.appleskin;

import info.mudbourn.mmsorigins.power.EdibleItemPower;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import squeek.appleskin.helpers.ConsumableFood;
import squeek.appleskin.helpers.FoodHelper;

@Mixin(value = FoodHelper.class, remap = false)
public class AppleSkinEdibleItemMixin {

    @Inject(method = "isFood", at = @At("HEAD"), cancellable = true)
    private static void mmsOrigins$edibleIsFood(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (mmsOrigins$find(stack) != null) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getDefaultFoodValues", at = @At("HEAD"), cancellable = true)
    private static void mmsOrigins$edibleFoodValues(ItemStack stack, CallbackInfoReturnable<ConsumableFood> cir) {
        EdibleItemPower power = mmsOrigins$find(stack);
        if (power != null) {
            cir.setReturnValue(new ConsumableFood(
                power.getFood(),
                power.getConsumable()));
        }
    }

    private static EdibleItemPower mmsOrigins$find(ItemStack stack) {
        Minecraft client = Minecraft.getInstance();
        return client == null || client.player == null
            ? null
            : EdibleItemPower.find(
                client.player,
                stack);
    }
}
