package net.doomxd.boe.datagen;

import net.doomxd.boe.BeyondOnesEyes;
import net.doomxd.boe.block.ModBlocks;
import net.doomxd.boe.item.ModItems;
import net.doomxd.boe.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture, @Nullable BlockTagsProvider blockTagsProvider) {
        super(output, registryLookupFuture, blockTagsProvider);
    }

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        //valueLookupBuilder(ModTags.Items.dfdsdfsfdfds).add(ModItems.LESOLITE).add(Items.ACACIA_BOAT);
        tag(ItemTags.SAPLINGS)
                .add(ModItems.getRK(ModBlocks.ELSEWHERE_WOOD_SAPLING.asItem()));

        tag(ModTags.Items.REPAIRS_REALMGLASS)
                .add(ModItems.getRK(ModItems.REALMGLASS_SHARD));


        tag(ItemTags.AXES)
                .add(ModItems.getRK(ModItems.REALMBREAKER));

        tag(ItemTags.SWORDS)
                .add(ModItems.getRK(ModItems.FRAYBLADE))
                .add(ModItems.getRK(ModItems.REALMDANCER))
                .add(ModItems.getRK(ModItems.HARVESTERS_SCYTHE));

        tag(ItemTags.PLANKS)
                .add(ModItems.getRK(ModBlocks.ELSEWHERE_WOOD_PLANKS.asItem()))
                .add(ModItems.getRK(ModBlocks.FRAYGLASS_WILLOW_WOOD_PLANKS.asItem()))
                .add(ModItems.getRK(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD_PLANKS.asItem()));


        tag(ItemTags.LEAVES)
                .add(ModItems.getRK(ModBlocks.ELSEWHERE_LEAVES.asItem()))
                .add(ModItems.getRK(ModBlocks.FRAYGLASS_LEAVES.asItem()));

    }
}
