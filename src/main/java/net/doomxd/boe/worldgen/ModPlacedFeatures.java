package net.doomxd.boe.worldgen;

import net.doomxd.boe.BeyondOnesEyes;
import net.doomxd.boe.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;


import java.util.List;

public class ModPlacedFeatures {
    // PF has CF
    // CF Placed down in the world
    // How placed, how many placed, where placed.


    public static final ResourceKey<PlacedFeature> GILDED_FRAYGLASS_PLACED_KEY = registerKey("gilded_frayglass_placed");
    public static final ResourceKey<PlacedFeature> FRAYGLASS_PLACED_KEY = registerKey("frayglass_placed");
    public static final ResourceKey<PlacedFeature> ELSEWOOD_PLACED_KEY = registerKey("elsewood_placed");
    public static final ResourceKey<PlacedFeature> OVERWORLD_LESOLITE_ORE_PLACED_KEY = registerKey("lesolite_ore_placed");
    public static final ResourceKey<PlacedFeature> FRAYING_FERN_PLACED_KEY = registerKey("fraying_fern");


    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, FRAYING_FERN_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FRAYING_FERN),
                List.of(RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, OVERWORLD_LESOLITE_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_LESOLITE_ORE),
                OrePlacements.rareOrePlacement(12, HeightRangePlacement.triangle(VerticalAnchor.absolute(-50), VerticalAnchor.absolute(0))), ModBlocks.FRAYGLASS_WILLOW_SAPLING);

        register(context, ELSEWOOD_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ELSEWHERE_WOOD_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.1f, 2),
                        ModBlocks.ELSEWHERE_WOOD_SAPLING), ModBlocks.ELSEWHERE_WOOD_SAPLING);


        register(context, GILDED_FRAYGLASS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GILDED_FRAYGLASS_WOOD_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 2 ), ModBlocks.GILDED_FRAYGLASS_WILLOW_SAPLING),
                ModBlocks.GILDED_FRAYGLASS_WILLOW_SAPLING);

        register(context, FRAYGLASS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FRAYGLASS_WOOD_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 2 ), ModBlocks.FRAYGLASS_WILLOW_SAPLING),
                ModBlocks.FRAYGLASS_WILLOW_SAPLING);
        //Tree will only spawn on blocks the sapling can be placed on YOU NEED TWO PARAMS OF THE SAPLING TO DO THAT


    }



    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(BeyondOnesEyes.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                 Holder<ConfiguredFeature<?,?>> configuration, List<PlacementModifier> modifiers, Block frayglassWillowSapling) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                 Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}