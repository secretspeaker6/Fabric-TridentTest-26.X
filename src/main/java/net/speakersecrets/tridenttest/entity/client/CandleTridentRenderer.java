package net.speakersecrets.tridenttest.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Transformation;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.object.projectile.TridentModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

import java.util.function.Consumer;

public class CandleTridentRenderer implements NoDataSpecialModelRenderer {

    public static final Transformation DEFAULT_TRANSFORMATION = new Transformation((Vector3fc)null, (Quaternionfc)null, new Vector3f(1.0F, -1.0F, -1.0F), (Quaternionfc)null);
    private final CandleTridentModel model;

    public CandleTridentRenderer(final CandleTridentModel model) {
        this.model = model;
    }

    public void submit(final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final int overlayCoords, final boolean hasFoil, final int outlineColor) {
        submitNodeCollector.submitModelPart(this.model.root(), poseStack, this.model.renderType(TridentModel.TEXTURE), lightCoords, overlayCoords, (TextureAtlasSprite)null, false, hasFoil, -1, (ModelFeatureRenderer.CrumblingOverlay)null, outlineColor);
    }

    public void getExtents(final Consumer<Vector3fc> output) {
        PoseStack poseStack = new PoseStack();
        this.model.root().getExtentsForGui(poseStack, output);
    }

    @Environment(EnvType.CLIENT)
    public static record Unbaked() implements NoDataSpecialModelRenderer.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(new Unbaked());

        public Unbaked() {
        }

        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }

        public CandleTridentRenderer bake(final BakingContext context) {
            return new CandleTridentRenderer(new CandleTridentModel(context.entityModelSet().bakeLayer(ModModelLayerLocations.CANDLE_TRIDENT)));
        }
    }
}
