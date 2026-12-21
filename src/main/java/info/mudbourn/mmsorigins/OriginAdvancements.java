package info.mudbourn.mmsorigins;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.level.ServerPlayer;

import java.util.Locale;

public enum OriginAdvancements {
    PIGLIN_KIN_BARTER,
    PIGLIN_BRUTE_BARTER,
    FLORAN_GROVEKEEPER,
    FLORAN_RECLAIM,
    FAIRY_TOP_SPEED,
    FAIRY_BLESSING,
    FAIRY_ANXIOUS_HEART;

    private final Identifier id = Identifier.fromNamespaceAndPath(
        "mms_gameplay",
        "origin/" + name().toLowerCase(Locale.ROOT).replaceFirst("_", "/")
    );

    public void grant(ServerPlayer player) {
        AdvancementHolder advancement = player.level().getServer().getAdvancements().get(this.id);

        if (advancement == null) return;

        PlayerAdvancements advancements = player.getAdvancements();

        for (String criterion : advancements.getOrStartProgress(advancement).getRemainingCriteria()) {
            advancements.award(
                advancement,
                criterion
            );
        }
    }
}
