package com.modforge.swift_blade;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SwiftBladeMod implements ModInitializer {
    public static final String MOD_ID = "swift_blade";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item SWIFT_BLADE = new SwiftBladeItem(
        ToolMaterials.DIAMOND,
        new Item.Settings().maxDamage(500)
    );

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "swift_blade"), SWIFT_BLADE);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> {
            content.add(SWIFT_BLADE);
        });

        LOGGER.info("Swift Blade has been sharpened and is ready for combat!");
    }
}
