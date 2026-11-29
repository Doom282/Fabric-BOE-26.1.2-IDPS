package net.doomxd.boe.enchantment;

import com.mojang.serialization.MapCodec;
import net.doomxd.boe.BeyondOnesEyes;
import net.doomxd.boe.componet.ModComponents;
import net.doomxd.boe.enchantment.custom.ImbuedLensEnchantmentEffect;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;

public class ModEnchantmentEffects {
	public static final ResourceKey<Enchantment> IMBUED_LENS = key("imbued_lens");
	public static MapCodec<ImbuedLensEnchantmentEffect> IMBUED_LENS_EFFECT = register("imbued_lens_effect", ImbuedLensEnchantmentEffect.CODEC);
	//public static MapCodec<LightningEnchantmentEffect> LIGHTNING_EFFECT = register("lightning_effect", LightningEnchantmentEffect.CODEC);

	private static <T extends EnchantmentEntityEffect> MapCodec<T> register(String id, MapCodec<T> codec) {
		return Registry.register(BuiltInRegistries.ENCHANTMENT_ENTITY_EFFECT_TYPE, BeyondOnesEyes.MOD_ID, codec);
	}

	public static void registerModEnchantmentEffects() {
		BeyondOnesEyes.LOGGER.info("Registering EnchantmentEffects for" + BeyondOnesEyes.MOD_ID);
		//Registry.register(BuiltInRegistries.ENCHANTMENT_EFFECT_COMPONENT_TYPE, ModEnchantmentEffects.IMBUED_LENS, ModComponents.IMBUED_LENS_COMPONENT);
	}

	private static ResourceKey<Enchantment> key(String path) {
		Identifier id = BeyondOnesEyes.id(path);
		return ResourceKey.create(Registries.ENCHANTMENT, id);
	}


}