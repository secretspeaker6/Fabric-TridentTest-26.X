package net.speakersecrets.tridenttest;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import net.speakersecrets.tridenttest.entity.ModEntities;
import net.speakersecrets.tridenttest.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TridentTest implements ModInitializer {
	public static final String MOD_ID = "tridenttest";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModEntities.registerModEntities();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
