package info.mudbourn.mmsorigins.mixin;

import info.mudbourn.mmsorigins.power.FoodInversion;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(FoodProperties.class)
public class FoodInversionMixin {

    @ModifyArg(
        method = "onConsume",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/food/FoodData;eat(Lnet/minecraft/world/food/FoodProperties;)V"))
    private FoodProperties mmsOrigins$invertCooked(
            FoodProperties original,
            Level level,
            LivingEntity entity,
            ItemStack stack,
            Consumable consumable) {
        FoodInversion.spoil(
            entity,
            stack);
        return FoodInversion.apply(
            entity,
            stack,
            original);
    }
}
