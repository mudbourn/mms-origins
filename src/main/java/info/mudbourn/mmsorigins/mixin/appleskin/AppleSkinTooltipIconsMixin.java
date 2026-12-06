package info.mudbourn.mmsorigins.mixin.appleskin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import info.mudbourn.mmsorigins.client.HungerSkin;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import squeek.appleskin.client.TooltipOverlayHandler;

@Mixin(value = TooltipOverlayHandler.class, remap = false)
public abstract class AppleSkinTooltipIconsMixin {

    @ModifyExpressionValue(
        method = "onRenderTooltip",
        at = @At(
            value = "FIELD",
            target = "Lsqueek/appleskin/helpers/TextureHelper;MOD_ICONS:Lnet/minecraft/resources/Identifier;"))
    private Identifier mmsOrigins$skinIcons(Identifier texture) {
        return HungerSkin.icons(texture);
    }

    @ModifyExpressionValue(
        method = "onRenderTooltip",
        at = @At(
            value = "FIELD",
            target = "Lsqueek/appleskin/helpers/TextureHelper;HUNGER_OUTLINE_SPRITE:Lnet/minecraft/resources/Identifier;"))
    private Identifier mmsOrigins$skinOutline(Identifier sprite) {
        return HungerSkin.outline(sprite);
    }
}
