package net.speakersecrets.tridenttest.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Weapon;
import net.speakersecrets.tridenttest.TridentTest;
import net.speakersecrets.tridenttest.item.custom.CandleTridentItem;

import java.util.function.Function;

public class ModItems {
    public static final Item CandleTrident = registerItem( "candle_trident", properties -> new CandleTridentItem(properties.rarity(Rarity.EPIC).attributes(CandleTridentItem.createAttributes()).component(DataComponents.TOOL, CandleTridentItem.createToolProperties()).component(DataComponents.WEAPON, new Weapon(1))));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TridentTest.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(TridentTest.MOD_ID, name)))));
    }

    public static void registerModItems() {
        TridentTest.LOGGER.info("Registering Mod Items for " + TridentTest.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
            output.accept(CandleTrident);
        });
    }
}
