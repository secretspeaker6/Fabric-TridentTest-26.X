package net.speakersecrets.tridenttest.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.speakersecrets.tridenttest.TridentTest;
import net.speakersecrets.tridenttest.entity.projectile.arrow.CandleTridentEntity;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> CANDLE_TRIDENT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(TridentTest.MOD_ID, "candle_trident"));

    public static final EntityType<CandleTridentEntity> CANDLE_TRIDENT = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(TridentTest.MOD_ID, "candle_trident"),
            EntityType.Builder.<CandleTridentEntity>of(CandleTridentEntity::new,MobCategory.MISC)
                    .noLootTable().sized(0.5f, 0.5f).eyeHeight(0.13F)
                    .clientTrackingRange(4)
                    .updateInterval(20).build(CANDLE_TRIDENT_KEY));

    public static void registerModEntities() {
        TridentTest.LOGGER.info("Registering Mod Entities for " + TridentTest.MOD_ID);
    }
}


