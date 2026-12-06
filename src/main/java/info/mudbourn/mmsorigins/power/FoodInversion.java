package info.mudbourn.mmsorigins.power;

import info.mudbourn.mmsorigins.MmsOriginsPowers;
import info.mudbourn.mmsorigins.network.FoodSwapsPayload;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.SingleRecipeInput;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class FoodInversion {

    private static RecipeManager cachedFor;
    private static final int SPOIL_TICKS = 600;
    private static Map<Item, FoodProperties> swaps = Map.of();
    private static Set<Item> cookedItems = Set.of();
    private static volatile Map<Item, FoodProperties> clientSwaps = Map.of();

    private FoodInversion() {
    }

    public static void register() {
        PayloadTypeRegistry.clientboundPlay().register(
            FoodSwapsPayload.TYPE,
            FoodSwapsPayload.CODEC);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> send(
            handler.getPlayer(),
            server));
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resources, success) -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                send(
                    player,
                    server);
            }
        });
    }

    public static void receive(Map<Item, FoodProperties> received) {
        clientSwaps = Map.copyOf(received);
    }

    private static void send(ServerPlayer player, MinecraftServer server) {
        if (ServerPlayNetworking.canSend(player, FoodSwapsPayload.TYPE)) {
            ServerPlayNetworking.send(
                player,
                new FoodSwapsPayload(swapsFor(server.getRecipeManager())));
        }
    }

    public static FoodProperties apply(
            LivingEntity entity,
            ItemStack stack,
            FoodProperties original) {
        if (!(entity instanceof Player player)
                || !inverts(player)) {
            return original;
        }
        Map<Item, FoodProperties> table = player.level().isClientSide()
            ? clientSwaps
            : swapsFor(player.level().getServer().getRecipeManager());
        FoodProperties swapped = table.get(stack.getItem());
        if (swapped == null) {
            return original;
        }
        return new FoodProperties(
            swapped.nutrition(),
            swapped.saturation(),
            original.canAlwaysEat());
    }

    public static void spoil(LivingEntity entity, ItemStack stack) {
        if (!(entity instanceof Player player)
                || player.level().isClientSide()
                || !eatsRot(player)) {
            return;
        }
        swapsFor(player.level().getServer().getRecipeManager());
        if (cookedItems.contains(stack.getItem())) {
            player.forceAddEffect(
                new MobEffectInstance(
                    MobEffects.HUNGER,
                    SPOIL_TICKS),
                null);
        }
    }

    private static boolean inverts(Player player) {
        return MmsOriginsPowers.holds(player, MmsOriginsPowers.FRESH_KILL)
            || eatsRot(player);
    }

    private static boolean eatsRot(Player player) {
        return MmsOriginsPowers.holds(player, MmsOriginsPowers.ROT_EATER)
            || MmsOriginsPowers.TURNED_CRAVING.isActive(player);
    }

    private static synchronized Map<Item, FoodProperties> swapsFor(RecipeManager manager) {
        if (manager == cachedFor) {
            return swaps;
        }
        Map<Item, FoodProperties> built = new HashMap<>();
        Set<Item> outputs = new HashSet<>();
        for (RecipeHolder<?> holder : manager.getRecipes()) {
            if (!(holder.value() instanceof AbstractCookingRecipe recipe)) {
                continue;
            }
            for (Holder<Item> input : recipe.input().items().toList()) {
                ItemStack raw = new ItemStack(input);
                FoodProperties rawFood = raw.get(DataComponents.FOOD);
                if (rawFood == null) {
                    continue;
                }
                ItemStack cooked = recipe.assemble(new SingleRecipeInput(raw));
                FoodProperties cookedFood = cooked.get(DataComponents.FOOD);
                if (cookedFood == null || cooked.getItem() == raw.getItem()) {
                    continue;
                }
                built.putIfAbsent(raw.getItem(), cookedFood);
                built.putIfAbsent(cooked.getItem(), rawFood);
                outputs.add(cooked.getItem());
            }
        }
        swaps = built;
        cookedItems = outputs;
        cachedFor = manager;
        return swaps;
    }
}
