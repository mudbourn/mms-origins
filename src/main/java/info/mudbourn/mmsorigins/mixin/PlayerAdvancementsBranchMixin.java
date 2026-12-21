package info.mudbourn.mmsorigins.mixin;

import info.mudbourn.mmsorigins.OriginBranches;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementNode;
import net.minecraft.advancements.AdvancementTree;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.advancements.AdvancementVisibilityEvaluator;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.Set;

@Mixin(PlayerAdvancements.class)
public abstract class PlayerAdvancementsBranchMixin {

    @Shadow
    private AdvancementTree tree;

    @Shadow
    @Final
    private Set<AdvancementHolder> progressChanged;

    @Shadow
    @Final
    private Set<AdvancementNode> rootsToUpdate;

    @Shadow
    private boolean isFirstPacket;

    @Unique
    private String mmsOrigins$branch = "";

    @Shadow
    public abstract void flushDirty(ServerPlayer player, boolean showAdvancements);

    @Inject(
        method = "flushDirty",
        at = @At("HEAD")
    )
    private void mmsOrigins$followOrigin(
        ServerPlayer player,
        boolean showAdvancements,
        CallbackInfo ci
    ) {
        String origin = OriginBranches.current(player);

        if (origin.equals(this.mmsOrigins$branch)) return;

        this.mmsOrigins$branch = origin;

        AdvancementNode root = this.tree.get(OriginBranches.ROOT);

        if (root == null) return;

        this.rootsToUpdate.add(root);

        if (this.isFirstPacket) return;

        Set<AdvancementHolder> earned = new HashSet<>(this.progressChanged);

        this.flushDirty(
            player,
            false
        );

        this.progressChanged.addAll(earned);
    }

    @ModifyArg(
        method = "updateTreeVisibility",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/server/advancements/AdvancementVisibilityEvaluator;evaluateVisibility(Lnet/minecraft/advancements/AdvancementNode;Ljava/util/function/Predicate;Lnet/minecraft/server/advancements/AdvancementVisibilityEvaluator$Output;)V"
        ),
        index = 2
    )
    private AdvancementVisibilityEvaluator.Output mmsOrigins$hideOtherBranches(AdvancementVisibilityEvaluator.Output output) {
        return (node, visible) -> output.accept(
            node,
            visible && OriginBranches.shows(
                this.mmsOrigins$branch,
                node.holder().id()
            )
        );
    }
}
