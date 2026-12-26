package net.speakersecrets.tridenttest.entity.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import net.speakersecrets.tridenttest.TridentTest;

public class ModModelLayerLocations {
    public static final ModelLayerLocation CANDLE_TRIDENT =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(TridentTest.MOD_ID, "candle_trident"), "main");
}
