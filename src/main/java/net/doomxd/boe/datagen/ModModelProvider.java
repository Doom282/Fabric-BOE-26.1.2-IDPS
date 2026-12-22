package net.doomxd.boe.datagen;

import net.doomxd.boe.block.ModBlocks;
import net.doomxd.boe.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {


    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.LESOLITE_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.ELSEWHERE_WOOD_PLANKS);
        blockModelGenerators.createTrivialCube(ModBlocks.ELSEWHERE_WOOD);
        blockModelGenerators.createTrivialCube(ModBlocks.FRAYGLASS_LEAVES);
        blockModelGenerators.createTrivialCube(ModBlocks.ELSEWHERE_LEAVES);
        blockModelGenerators.createTrivialCube(ModBlocks.ELSEWHERE_BARRIER);
        blockModelGenerators.createTrivialCube(ModBlocks.FRAYGLASS_WILLOW_WOOD_PLANKS);
        blockModelGenerators.createTrivialCube(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD_PLANKS);

        blockModelGenerators.woodProvider(ModBlocks.FRAYGLASS_WILLOW_LOG).log(ModBlocks.FRAYGLASS_WILLOW_LOG).wood(ModBlocks.FRAYGLASS_WILLOW_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.GILDED_FRAYGLASS_WILLOW_LOG).log(ModBlocks.GILDED_FRAYGLASS_WILLOW_LOG).wood(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD);

        blockModelGenerators.createPlantWithDefaultItem(ModBlocks.FRAYGLASS_WILLOW_SAPLING,
                ModBlocks.POTTED_FRAYGLASS_WILLOW_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);

        blockModelGenerators.createPlantWithDefaultItem(ModBlocks.ELSEWHERE_WOOD_SAPLING,
                ModBlocks.POTTED_ELSEWHERE_WOOD_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);

        blockModelGenerators.createPlantWithDefaultItem(ModBlocks.FRAYING_FERN_BLOCK, ModBlocks.POTTED_FRAYING_FERN_BLOCK, BlockModelGenerators.PlantType.NOT_TINTED);

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.LESOLITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.REALM_REWINDER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WEAVERIPPER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.LESOLITE_POOR_LENS, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.FRAYGLASS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FRAYGLASS_SHARD, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ELSEWHERE_GLASS_SHARD, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ELSEWHERE_GLASS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.REALMGLASS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.REALMGLASS_SHARD, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.REALMBREAKER, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FRAYBLADE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.REALMDANCER, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.HARVESTERS_SCYTHE, ModelTemplates.FLAT_HANDHELD_ITEM);
    }
}
