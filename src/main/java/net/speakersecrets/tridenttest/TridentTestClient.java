package net.speakersecrets.tridenttest;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.speakersecrets.tridenttest.entity.ModEntities;
import net.speakersecrets.tridenttest.entity.client.CandleTridentModel;
import net.speakersecrets.tridenttest.entity.client.CandleTridentRenderer;
import net.speakersecrets.tridenttest.entity.client.ModModelLayerLocations;

public class TridentTestClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.CANDLE_TRIDENT, CandleTridentModel::createBodyLayer);
        EntityRenderers.register(ModEntities.CANDLE_TRIDENT, CandleTridentRenderer::new);
    }
}
