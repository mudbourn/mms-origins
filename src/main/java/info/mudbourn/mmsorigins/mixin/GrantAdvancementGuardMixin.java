package info.mudbourn.mmsorigins.mixin;

import io.github.apace100.apoli.power.factory.action.entity.GrantAdvancementAction;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GrantAdvancementAction.class)
public abstract class GrantAdvancementGuardMixin {

    @Inject(
        method = "grant",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void mmsOrigins$skipMissing(
        ServerPlayer player,
        AdvancementHolder advancement,
        CallbackInfo ci
    ) {
        if (advancement == null) ci.cancel();
    }
}
