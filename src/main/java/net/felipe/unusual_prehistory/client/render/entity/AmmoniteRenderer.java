package net.felipe.unusual_prehistory.client.render.entity;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.client.model.AmmoniteModel;
import net.felipe.unusual_prehistory.entity.stone_fossil.Ammonite;
import net.felipe.unusual_prehistory.registry.UP2ModelLayers;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

import java.util.Locale;

public class AmmoniteRenderer extends MobRenderer<Ammonite, AmmoniteModel> {

    private final AmmoniteModel hoplitesModel;
    private final AmmoniteModel crioceratitesModel;
    private final AmmoniteModel nostocerasModel;
    private final AmmoniteModel pinacocerasModel;
    private final AmmoniteModel tropitesModel;

    public AmmoniteRenderer(EntityRendererProvider.Context context) {
        super(context, new AmmoniteModel(context.bakeLayer(UP2ModelLayers.AMMONITE_HOPLITES)), 0.25F);
        this.hoplitesModel = new AmmoniteModel(context.bakeLayer(UP2ModelLayers.AMMONITE_HOPLITES));
        this.crioceratitesModel = new AmmoniteModel(context.bakeLayer(UP2ModelLayers.AMMONITE_CRIOCERATITES));
        this.nostocerasModel = new AmmoniteModel(context.bakeLayer(UP2ModelLayers.AMMONITE_NOSTOCERAS));
        this.pinacocerasModel = new AmmoniteModel(context.bakeLayer(UP2ModelLayers.AMMONITE_PINACOCERAS));
        this.tropitesModel = new AmmoniteModel(context.bakeLayer(UP2ModelLayers.AMMONITE_TROPITES));
    }

    @Override
    public void render(Ammonite entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        Ammonite.AmmoniteVariant variant = entity.getVariant();
        switch (variant) {
            case AMMONITE_CRIOCERATITES:
                this.model = this.crioceratitesModel;
                break;
            case AMMONITE_NOSTOCERAS:
                this.model = this.nostocerasModel;
                break;
            case AMMONITE_PINACOCERAS:
                this.model = this.pinacocerasModel;
                break;
            case AMMONITE_TROPITES:
                this.model = this.tropitesModel;
                break;
            default:
                this.model = this.hoplitesModel;
                break;
        }
        super.render(entity, entityYaw, partialTicks, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(Ammonite entity) {
        Ammonite.AmmoniteVariant variant = entity.getVariant();
        return UnusualPrehistory2.location("textures/entity/ammonite/" + variant.name().toLowerCase(Locale.ROOT) + ".png");
    }
}
