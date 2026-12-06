package info.mudbourn.mmsorigins.client;

import info.mudbourn.mmsorigins.power.FoodInversion;
import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.power.ModifyFoodPower;
import io.github.apace100.apoli.power.PreventItemUsePower;
import io.github.apace100.apoli.util.modifier.Modifier;
import io.github.apace100.apoli.util.modifier.ModifierUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import squeek.appleskin.api.AppleSkinApi;
import squeek.appleskin.api.event.FoodValuesEvent;
import squeek.appleskin.api.event.HUDOverlayEvent;
import squeek.appleskin.api.event.TooltipOverlayEvent;

import java.util.ArrayList;
import java.util.List;

public class AppleSkinCompat implements AppleSkinApi {

    @Override
    public void registerEvents() {
        FoodValuesEvent.EVENT.register(AppleSkinCompat::modifyFoodValues);
        TooltipOverlayEvent.Pre.EVENT.register(event -> {
            if (prevented(
                Minecraft.getInstance().player,
                event.itemStack)) {
                event.isCanceled = true;
            }
        });
        HUDOverlayEvent.HungerRestored.EVENT.register(event -> {
            if (prevented(
                Minecraft.getInstance().player,
                event.itemStack)) {
                event.isCanceled = true;
            }
        });
        HUDOverlayEvent.HealthRestored.EVENT.register(event -> {
            if (prevented(
                Minecraft.getInstance().player,
                event.itemStack)) {
                event.isCanceled = true;
            }
        });
    }

    private static boolean prevented(Player player, ItemStack stack) {
        return player != null
            && PowerHolderComponent.getPowers(player, PreventItemUsePower.class)
                .stream()
                .anyMatch(power -> power.doesPrevent(stack));
    }

    private static void modifyFoodValues(FoodValuesEvent event) {
        FoodProperties base = FoodInversion.apply(
            event.player,
            event.itemStack,
            event.modifiedFoodComponent);
        if (prevented(
            event.player,
            event.itemStack)) {
            event.modifiedFoodComponent = new FoodProperties(
                0,
                0.0F,
                base.canAlwaysEat());
            return;
        }
        List<Modifier> foodModifiers = new ArrayList<>();
        List<Modifier> saturationModifiers = new ArrayList<>();
        for (ModifyFoodPower power : PowerHolderComponent.getPowers(event.player, ModifyFoodPower.class)) {
            if (power.doesApply(event.itemStack)) {
                foodModifiers.addAll(power.getFoodModifiers());
                saturationModifiers.addAll(power.getSaturationModifiers());
            }
        }
        int nutrition = (int) ModifierUtil.applyModifiers(
            event.player,
            foodModifiers,
            base.nutrition());
        float saturation = (float) ModifierUtil.applyModifiers(
            event.player,
            saturationModifiers,
            base.saturation());
        event.modifiedFoodComponent = new FoodProperties(
            nutrition,
            saturation,
            base.canAlwaysEat());
    }
}
