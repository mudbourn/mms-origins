package info.mudbourn.mmsorigins.effect;

import info.mudbourn.mmsorigins.MmsOrigins;
import java.util.Map;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetPotionFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;

public final class MmsPotions {

    public static final int WATER_RESISTANCE_TICKS = 3600;
    public static final int LONG_WATER_RESISTANCE_TICKS = 9600;
    public static final int APPLE_WATER_RESISTANCE_TICKS = 6000;

    private static final Map<ResourceKey<LootTable>, Float> CHEST_CHANCES = Map.of(
        BuiltInLootTables.IGLOO_CHEST,
        0.005F,
        BuiltInLootTables.ANCIENT_CITY,
        0.025F,
        BuiltInLootTables.SHIPWRECK_TREASURE,
        0.2F,
        BuiltInLootTables.BURIED_TREASURE,
        0.05F,
        BuiltInLootTables.SIMPLE_DUNGEON,
        0.03F,
        BuiltInLootTables.END_CITY_TREASURE,
        0.03F);

    private static final Map<ResourceKey<LootTable>, Float> LONG_CHEST_CHANCES = Map.of(
        BuiltInLootTables.ANCIENT_CITY,
        0.09F,
        BuiltInLootTables.SHIPWRECK_TREASURE,
        0.09F,
        BuiltInLootTables.BURIED_TREASURE,
        0.023F,
        BuiltInLootTables.END_CITY_TREASURE,
        0.005F,
        BuiltInLootTables.TRIAL_CHAMBERS_SUPPLY,
        0.12F);

    public static final Holder<Potion> WATER_RESISTANCE = create(
        "water_resistance_potion",
        WATER_RESISTANCE_TICKS);

    public static final Holder<Potion> LONG_WATER_RESISTANCE = create(
        "long_water_resistance_potion",
        LONG_WATER_RESISTANCE_TICKS);

    private MmsPotions() {
    }

    public static void register() {
        addToChests(
            CHEST_CHANCES,
            WATER_RESISTANCE);
        addToChests(
            LONG_CHEST_CHANCES,
            LONG_WATER_RESISTANCE);
    }

    private static void addToChests(Map<ResourceKey<LootTable>, Float> chances, Holder<Potion> potion) {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            Float chance = chances.get(key);
            if (chance != null) {
                tableBuilder.pool(
                    LootPool.lootPool()
                        .setRolls(Holder.direct(new ConstantValue(1)))
                        .when(LootItemRandomChanceCondition.randomChance(chance))
                        .add(LootItem.lootTableItem(Items.POTION).apply(SetPotionFunction.setPotion(potion)))
                        .build());
            }
        });
    }

    private static Holder<Potion> create(String name, int ticks) {
        return Registry.registerForHolder(
            BuiltInRegistries.POTION,
            Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, name),
            new Potion(
                name,
                new MobEffectInstance(MmsMobEffects.WATER_RESISTANCE, ticks, 0)));
    }
}
