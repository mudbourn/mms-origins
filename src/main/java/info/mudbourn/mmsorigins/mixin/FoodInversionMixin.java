package info.mudbourn.mmsorigins.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import info.mudbourn.mmsorigins.power.FoodInversion;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FoodProperties.class)
public class FoodInversionMixin {

    @WrapOperation(
        method = "onConsume",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/food/FoodData;eat(Lnet/minecraft/world/food/FoodProperties;)V"))
    private void mmsOrigins$invertCooked(
            FoodData food,
            FoodProperties original,
            Operation<Void> eat,
            Level level,
            LivingEntity entity,
            ItemStack stack,
            Consumable consumable) {
        FoodInversion.spoil(
            entity,
            stack);
        eat.call(
            food,
            FoodInversion.apply(
                entity,
                stack,
                original));
    }
}
