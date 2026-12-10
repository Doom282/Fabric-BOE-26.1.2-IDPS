package net.doomxd.boe.worldgen.gen;

import net.doomxd.boe.worldgen.ModPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;

public class ModWorldGeneration {
    public static void generateModWorldGen() {
        /* UNDERGROUND ORES */

        // Example for individual Biomes
        // BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DEEP_OCEAN, Biomes.BADLANDS),
        //         GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.OVERWORLD_FLUORITE_ORE_PLACED_KEY);


        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.SNOWY_BEACH, Biomes.SNOWY_PLAINS, Biomes.ICE_SPIKES, Biomes.STONY_PEAKS, Biomes.STONY_SHORE, Biomes.SNOWY_SLOPES, Biomes.TAIGA, Biomes.SNOWY_TAIGA),
                GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FRAYGLASS_PLACED_KEY);

        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.SNOWY_BEACH, Biomes.SNOWY_PLAINS, Biomes.ICE_SPIKES, Biomes.STONY_PEAKS, Biomes.STONY_SHORE, Biomes.SNOWY_SLOPES, Biomes.TAIGA, Biomes.SNOWY_TAIGA, Biomes.PLAINS, Biomes.SNOWY_TAIGA, Biomes.MEADOW),
                GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FRAYING_FERN_PLACED_KEY);


        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.SNOWY_BEACH, Biomes.SNOWY_PLAINS, Biomes.ICE_SPIKES, Biomes.STONY_PEAKS, Biomes.STONY_SHORE, Biomes.SNOWY_SLOPES, Biomes.PLAINS, Biomes.MEADOW, Biomes.TAIGA, Biomes.SNOWY_TAIGA),
                GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.GILDED_FRAYGLASS_PLACED_KEY);


        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.MEADOW, Biomes.STONY_PEAKS, Biomes.STONY_SHORE),
                GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.ELSEWOOD_PLACED_KEY);


        BiomeModifications.addFeature(BiomeSelectors.excludeByKey(Biomes.DEEP_DARK), GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.OVERWORLD_LESOLITE_ORE_PLACED_KEY);
    }
}