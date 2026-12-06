package info.mudbourn.mmsorigins.mixin.appleskin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import info.mudbourn.mmsorigins.client.HungerSkin;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import squeek.appleskin.client.HUDOverlayHandler;

@Mixin(value = HUDOverlayHandler.class, remap = false)
public abstract class AppleSkinHudIconsMixin {

    @ModifyExpressionValue(
        method = {
            "drawSaturationOverlay",
            "drawExhaustionOverlay"
        },
        at = @At(
            value = "FIELD",
            target = "Lsqueek/appleskin/helpers/TextureHelper;MOD_ICONS:Lnet/minecraft/resources/Identifier;"),
        require = 2)
    private Identifier mmsOrigins$skinIcons(Identifier texture) {
        return HungerSkin.icons(texture);
    }
}
