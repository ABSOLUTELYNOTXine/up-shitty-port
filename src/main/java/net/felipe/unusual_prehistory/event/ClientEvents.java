package net.felipe.unusual_prehistory.event;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.client.model.AmmoniteModel;
import net.felipe.unusual_prehistory.client.model.LeedsichthysModel;
import net.felipe.unusual_prehistory.client.particle.OutOfWaterBubbleParticle;
import net.felipe.unusual_prehistory.client.particle.SnowflakeParticle;
import net.felipe.unusual_prehistory.client.render.entity.AmmoniteRenderer;
import net.felipe.unusual_prehistory.client.render.entity.LeedsichthysRenderer;
import net.felipe.unusual_prehistory.client.screen.TransmogrifierScreen;
import net.felipe.unusual_prehistory.registry.UP2Entities;
import net.felipe.unusual_prehistory.registry.UP2Menus;
import net.felipe.unusual_prehistory.registry.UP2ModelLayers;
import net.felipe.unusual_prehistory.registry.UP2ParticleTypes;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;

@Mod.EventBusSubscriber(modid = UnusualPrehistory2.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(UP2Entities.AMMONITE.get(), AmmoniteRenderer::new);
        event.registerEntityRenderer(UP2Entities.LEEDSICHTHYS.get(), LeedsichthysRenderer::new);
    }

    @SubscribeEvent
    public static void registerEntityLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_CRIOCERATITES, AmmoniteModel::createCrioceratitesBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_HOPLITES, AmmoniteModel::createHoplitesBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_NOSTOCERAS, AmmoniteModel::createNostocerasBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_PINACOCERAS, AmmoniteModel::createPinacocerasBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_TROPITES, AmmoniteModel::createTropitesBodyLayer);

        event.registerLayerDefinition(UP2ModelLayers.LEEDSICHTHYS, LeedsichthysModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LEEDSICHTHYS_BABY, LeedsichthysModel::createBabyBodyLayer);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(
                    UP2Menus.TRANSMOGRIFIER.get(),
                    TransmogrifierScreen::new
            );
        });
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(UP2ParticleTypes.OOZE_BUBBLE.get(), OutOfWaterBubbleParticle.Factory::new);
        event.registerSpriteSet(UP2ParticleTypes.SNOWFLAKE.get(), SnowflakeParticle.Factory::new);
    }
}
