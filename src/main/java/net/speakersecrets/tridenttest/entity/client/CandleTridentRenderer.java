package net.speakersecrets.tridenttest.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;
import net.speakersecrets.tridenttest.entity.projectile.arrow.CandleTridentEntity;


public class CandleTridentRenderer extends EntityRenderer<CandleTridentEntity, CandleTridentRenderState> {
    public static final Identifier CANDLE_TRIDENT_LOCATION = Identifier.withDefaultNamespace("textures/entity/candle_trident.png");
    private final CandleTridentModel model;

    public CandleTridentRenderer(final EntityRendererProvider.Context context) {
        super(context);
        this.model = new CandleTridentModel(context.bakeLayer(ModModelLayerLocations.CANDLE_TRIDENT));
    }

    public void submit(final CandleTridentRenderState state, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(state.yRot - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(state.xRot + 90.0F));
        submitNodeCollector.order(0).submitModel(this.model, Unit.INSTANCE, poseStack, CANDLE_TRIDENT_LOCATION, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, (ModelFeatureRenderer.CrumblingOverlay)null);
        if (state.isFoil) {
            submitNodeCollector.order(1).submitModel(this.model, Unit.INSTANCE, poseStack, ItemFeatureRenderer.getFoilRenderType(this.model.renderType(CANDLE_TRIDENT_LOCATION), false), state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, (ModelFeatureRenderer.CrumblingOverlay)null);
        }

        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    public CandleTridentRenderState createRenderState() {
        return new CandleTridentRenderState();
    }

    public void extractRenderState(final CandleTridentEntity entity, final CandleTridentRenderState state, final float partialTicks) {
        super.extractRenderState (entity, state, partialTicks);
        state.yRot = entity.getYRot(partialTicks);
        state.xRot = entity.getXRot(partialTicks);
        state.isFoil = entity.isFoil();
    }
}
