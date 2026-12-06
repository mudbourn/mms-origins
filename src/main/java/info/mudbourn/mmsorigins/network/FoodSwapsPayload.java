package info.mudbourn.mmsorigins.network;

import info.mudbourn.mmsorigins.MmsOrigins;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.Map;

public record FoodSwapsPayload(Map<Item, FoodProperties> swaps) implements CustomPacketPayload {

    public static final Type<FoodSwapsPayload> TYPE =
        new Type<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "food_swaps"));

    public static final StreamCodec<RegistryFriendlyByteBuf, FoodSwapsPayload> CODEC = StreamCodec.composite(
        ByteBufCodecs.map(
            HashMap::new,
            ByteBufCodecs.registry(Registries.ITEM),
            FoodProperties.DIRECT_STREAM_CODEC),
        FoodSwapsPayload::swaps,
        FoodSwapsPayload::new);

    @Override
    public Type<FoodSwapsPayload> type() {
        return TYPE;
    }
}
