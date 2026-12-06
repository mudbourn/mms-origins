package info.mudbourn.mmsorigins.client;

import info.mudbourn.mmsorigins.MmsOrigins;
import info.mudbourn.mmsorigins.MmsOriginsPowers;
import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.apoli.power.PowerTypeReference;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

import java.util.List;
import java.util.Map;
import java.util.Set;

public final class HungerSkin {

    private static final String FUEL = "fuel";
    private static final String MEAT = "meat";
    private static final String MELON = "melon";
    private static final String CARROT = "carrot";
    private static final String PAW = "paw";

    private static final List<Map.Entry<PowerType<?>, String>> SKINS = List.of(
        Map.entry(ref("fuel_diet"), FUEL),
        Map.entry(ref("saprophyte_diet"), PAW),
        Map.entry(ref("carnivore_diet"), MEAT),
        Map.entry(ref("verdant_diet"), MELON),
        Map.entry(ref("vegetarian"), CARROT));

    private static final Set<String> OUTLINES = Set.of(
        FUEL,
        MEAT,
        PAW);

    private HungerSkin() {
    }

    private static PowerType<?> ref(String path) {
        return new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, path));
    }

    private static String skin() {
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return null;
        }
        for (Map.Entry<PowerType<?>, String> entry : SKINS) {
            if (MmsOriginsPowers.holds(player, entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    public static Identifier food(Identifier sprite) {
        String skin = skin();
        if (skin == null
                || !sprite.getNamespace().equals(Identifier.DEFAULT_NAMESPACE)
                || !sprite.getPath().startsWith("hud/food_")) {
            return sprite;
        }
        String name = sprite.getPath().substring("hud/".length());
        return Identifier.fromNamespaceAndPath(
            MmsOrigins.MOD_ID,
            "hud/hunger/" + skin + "/" + name);
    }

    public static Identifier icons(Identifier texture) {
        String skin = skin();
        if (skin == null) {
            return texture;
        }
        return Identifier.fromNamespaceAndPath(
            MmsOrigins.MOD_ID,
            "textures/gui/appleskin/" + skin + "_icons.png");
    }

    public static Identifier outline(Identifier sprite) {
        String skin = skin();
        if (skin == null || !OUTLINES.contains(skin)) {
            return sprite;
        }
        return Identifier.fromNamespaceAndPath(
            MmsOrigins.MOD_ID,
            "appleskin/" + skin + "_tooltip_hunger_outline");
    }
}
