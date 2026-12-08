package info.mudbourn.mmsorigins.mixin;

import info.mudbourn.mmsorigins.LegacyIds;
import net.minecraft.core.MappedRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MappedRegistry.class)
public abstract class RegistryLegacyIdMixin {

    @ModifyVariable(
        method = "get(Lnet/minecraft/resources/Identifier;)Ljava/util/Optional;",
        at = @At("HEAD"),
        argsOnly = true)
    private Identifier mmsOrigins$remapGet(Identifier id) {
        return LegacyIds.registryEntry(((MappedRegistry<?>) (Object) this).key(), id);
    }

    @ModifyVariable(
        method = "getValue(Lnet/minecraft/resources/Identifier;)Ljava/lang/Object;",
        at = @At("HEAD"),
        argsOnly = true)
    private Identifier mmsOrigins$remapGetValue(Identifier id) {
        return LegacyIds.registryEntry(((MappedRegistry<?>) (Object) this).key(), id);
    }

    @ModifyVariable(
        method = "get(Lnet/minecraft/resources/ResourceKey;)Ljava/util/Optional;",
        at = @At("HEAD"),
        argsOnly = true)
    private ResourceKey<?> mmsOrigins$remapGetKey(ResourceKey<?> key) {
        return LegacyIds.registryEntry(key);
    }

    @ModifyVariable(
        method = "getValue(Lnet/minecraft/resources/ResourceKey;)Ljava/lang/Object;",
        at = @At("HEAD"),
        argsOnly = true)
    private ResourceKey<?> mmsOrigins$remapGetValueKey(ResourceKey<?> key) {
        return LegacyIds.registryEntry(key);
    }
}
