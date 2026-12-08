package info.mudbourn.mmsorigins.mixin;

import info.mudbourn.mmsorigins.effect.MmsMobEffects;
import info.mudbourn.mmsorigins.effect.MmsPotions;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Consumable.class)
public class EnchantedAppleWaterResistanceMixin {

    @Inject(
        method = "onConsume",
        at = @At("HEAD"))
    private void mmsOrigins$grantWaterResistance(
            Level level,
            LivingEntity user,
            ItemStack stack,
            CallbackInfoReturnable<ItemStack> cir) {
        if (!level.isClientSide() && stack.is(Items.ENCHANTED_GOLDEN_APPLE)) {
            user.addEffect(
                new MobEffectInstance(
                    MmsMobEffects.WATER_RESISTANCE,
                    MmsPotions.APPLE_WATER_RESISTANCE_TICKS,
                    0));
        }
    }
}
