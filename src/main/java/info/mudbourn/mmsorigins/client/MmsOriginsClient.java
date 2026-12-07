package info.mudbourn.mmsorigins.client;

import info.mudbourn.mmsorigins.network.FoodSwapsPayload;
import info.mudbourn.mmsorigins.power.FoodInversion;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import info.mudbourn.mmsorigins.AvianClimb;
import info.mudbourn.mmsorigins.client.beastfolk.BeastfolkFeatureRenderer;
import info.mudbourn.mmsorigins.client.beastfolk.ClawsModel;
import info.mudbourn.mmsorigins.client.beastfolk.EarsModel;
import info.mudbourn.mmsorigins.client.beastfolk.TailModel;
import info.mudbourn.mmsorigins.client.entity.FloranHenchmanRenderer;
import info.mudbourn.mmsorigins.client.entity.WildfireShieldRenderer;
import info.mudbourn.mmsorigins.client.fur.FurFeatureRenderer;
import info.mudbourn.mmsorigins.client.fur.FurModels;
import info.mudbourn.mmsorigins.client.wings.ButterflyFlap;
import info.mudbourn.mmsorigins.client.wings.ButterflyWingsFeatureRenderer;
import info.mudbourn.mmsorigins.client.wings.ButterflyWingsModel;
import info.mudbourn.mmsorigins.client.wings.WingsFeatureRenderer;
import info.mudbourn.mmsorigins.entity.MmsEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;

/**
 * Client entrypoint for the ported Origin Furs and Icarus Wings model layers.
 *
 * <p>mms-origins is otherwise a datapack plus a server-side mixin; these exist only
 * because a fur and a custom wing are player-model additions keyed by origin, which no
 * Apoli power can express. Both are attached to every player renderer as feature layers,
 * and the origin and wing choice they draw are stamped onto the render state by
 * {@code PlayerRendererMixin}.
 */
public class MmsOriginsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FurModels.init();
        AvianClimb.setLocalJump(() -> Minecraft.getInstance().options.keyJump.isDown());
        EntityRendererRegistry.register(MmsEntities.FLORAN_HENCHMAN, FloranHenchmanRenderer::new);
        EntityRendererRegistry.register(MmsEntities.WILDFIRE_SHIELD, WildfireShieldRenderer::new);
        ModelLayerRegistry.registerModelLayer(ButterflyWingsModel.LAYER, ButterflyWingsModel::createLayer);
        ModelLayerRegistry.registerModelLayer(TailModel.LAYER, TailModel::createLayer);
        ModelLayerRegistry.registerModelLayer(EarsModel.LAYER, EarsModel::createLayer);
        ModelLayerRegistry.registerModelLayer(ClawsModel.LAYER, ClawsModel::createLayer);
        LivingEntityRenderLayerRegistrationCallback.EVENT.register(
                (entityType, renderer, helper, context) -> {
                    if (renderer instanceof AvatarRenderer player) {
                        helper.register(new FurFeatureRenderer(player));
                        helper.register(new BeastfolkFeatureRenderer(player, context::bakeLayer));
                        helper.register(new WingsFeatureRenderer(player,
                                context.bakeLayer(ModelLayers.ELYTRA)));
                        helper.register(new ButterflyWingsFeatureRenderer(player,
                                context.bakeLayer(ButterflyWingsModel.LAYER)));
                    }
                });
        GuardianBeamClient.register();
        ClientPlayNetworking.registerGlobalReceiver(
            FoodSwapsPayload.TYPE,
            (payload, context) -> FoodInversion.receive(payload.swaps()));
        WebLines.register();
        if (FabricLoader.getInstance().isModLoaded("combat_roll")) {
            AirRollGate.register();
        }
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            LavaViewState.tick(client);
            FlightSurge.tick(client);
            WebSwing.tick(client);
            WebLines.tick(client);
            if (client.level != null) {
                ButterflyFlap.tickAll(client.level.players());
            }
        });
    }
}
