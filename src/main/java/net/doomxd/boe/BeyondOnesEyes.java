package net.doomxd.boe;

import net.doomxd.boe.attachment.ModAttachments;
import net.doomxd.boe.attribute.ModAttributes;
import net.doomxd.boe.block.ModBlocks;
import net.doomxd.boe.block.entity.ModBlockEntities;
import net.doomxd.boe.componet.ModComponents;
import net.doomxd.boe.creativemodetab.ModCreativeModeTabs;
import net.doomxd.boe.effect.ModEffects;
import net.doomxd.boe.enchantment.ModEnchantmentEffects;
import net.doomxd.boe.item.ModItems;
import net.doomxd.boe.networking.ModPackets;
import net.doomxd.boe.timer.ModAddEffectTimer;
import net.doomxd.boe.timer.ModRemoveEffectTimer;
import net.doomxd.boe.toolmaterial.ModToolMaterials;
import net.doomxd.boe.worldgen.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BeyondOnesEyes implements ModInitializer {
	public static final String MOD_ID = "beyond_ones_eyes";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		ModToolMaterials.registerToolMaterials();
		ModEnchantmentEffects.registerModEnchantmentEffects();
		ModComponents.initialize();
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModBlockEntities.registerBlockEntities();
		ModWorldGeneration.generateModWorldGen();
		ModEffects.registerEffects();
		ModPackets.registerPackets();
		ModAddEffectTimer.register();
		ModRemoveEffectTimer.register();
		ModAttributes.registerAttributes();
		ModAttachments.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
