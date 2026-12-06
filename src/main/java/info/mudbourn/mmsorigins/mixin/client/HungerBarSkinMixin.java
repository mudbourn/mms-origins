package info.mudbourn.mmsorigins.mixin.client;

import info.mudbourn.mmsorigins.client.HungerSkin;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Hud.class)
public abstract class HungerBarSkinMixin {

    @ModifyArg(
        method = "extractFood",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"),
        index = 1)
    private Identifier mmsOrigins$skinFood(Identifier sprite) {
        return HungerSkin.food(sprite);
    }
}
