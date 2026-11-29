package net.doomxd.boe.datagen;

import net.doomxd.boe.BeyondOnesEyes;
import net.doomxd.boe.enchantment.ModEnchantmentEffects;
import net.doomxd.boe.enchantment.custom.ImbuedLensEnchantmentEffect;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentTarget;
import net.minecraft.world.item.enchantment.LevelBasedValue;

import java.util.concurrent.CompletableFuture;

import static net.minecraft.world.item.enchantment.EnchantmentTarget.*;

public class ModEnchantmentEffectsProvider extends FabricDynamicRegistryProvider {
    public ModEnchantmentEffectsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    private static void register(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> key, Enchantment.Builder builder) {
        context.register(key, builder.build(key.identifier()));
    }

    public static void bootstrap(BootstrapContext<Enchantment> context) {
        // ...
        register(context, ModEnchantmentEffects.IMBUED_LENS,
                Enchantment.enchantment(
                                Enchantment.definition(
                                        context.lookup(Registries.ITEM).getOrThrow(ItemTags.HEAD_ARMOR), // The items this enchantment can be applied to
                                        10, // The weight / probability of our enchantment being available in the enchanting table
                                        3, // The max level of the enchantment
                                        Enchantment.dynamicCost(1, 10), // The base minimum cost of the enchantment, and the additional cost for every level
                                        Enchantment.dynamicCost(1, 15), // Same as the other dynamic cost, but for the maximum instead
                                        5, // The cost to apply the enchantment in an anvil, in levels
                                        EquipmentSlotGroup.HAND // The slot types in which this enchantment will be able to apply its effects
                                )));
    }

    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.ENCHANTMENT, ModEnchantmentEffectsProvider::bootstrap);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        entries.addAll(registries.lookupOrThrow(Registries.ENCHANTMENT)); // Add all bootstrapped enchantments for the current mod id
    }

    @Override
    public String getName() {
        return "Enchantments";
    }



}
