package info.mudbourn.mmsorigins;

import io.github.apace100.origins.component.OriginComponent;
import io.github.apace100.origins.origin.Origin;
import io.github.apace100.origins.origin.OriginLayer;
import io.github.apace100.origins.origin.OriginLayers;
import io.github.apace100.origins.registry.ModComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public final class OriginBranches {

    public static final Identifier ROOT = Identifier.fromNamespaceAndPath(
        "mms_gameplay",
        "origin/root"
    );

    private static final Identifier LAYER = Identifier.fromNamespaceAndPath(
        "origins",
        "origin"
    );

    private static final String PREFIX = "origin/";

    private OriginBranches() {}

    public static String current(ServerPlayer player) {
        OriginComponent component = ModComponents.ORIGIN.maybeGet(player).orElse(null);
        OriginLayer layer = OriginLayers.getLayer(LAYER);

        if (component == null || layer == null || !component.hasOrigin(layer)) return "";

        Origin origin = component.getOrigin(layer);

        return origin == null ? "" : origin.getIdentifier().getPath();
    }

    public static boolean shows(String origin, Identifier advancement) {
        String branch = branch(advancement);

        return branch.isEmpty() || branch.equals(origin);
    }

    private static String branch(Identifier advancement) {
        String path = advancement.getPath();

        if (advancement.getNamespace().equals(ROOT.getNamespace())) {
            if (!path.startsWith(PREFIX)) return "";

            path = path.substring(PREFIX.length());
        } else if (!advancement.getNamespace().equals("mms_origins")) {
            return "";
        }

        int end = path.indexOf('/');

        return end < 0 ? "" : path.substring(0, end);
    }
}
