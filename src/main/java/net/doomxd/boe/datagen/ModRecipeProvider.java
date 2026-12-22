package net.doomxd.boe.datagen;

import net.doomxd.boe.block.ModBlocks;
import net.doomxd.boe.item.ModItems;
import net.doomxd.boe.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output)
        {
            @Override
            public void buildRecipes()
            {
                List<ItemLike> BOE_LESOLITE_ITEMS = List.of(ModItems.LESOLITE_POOR_LENS, ModItems.LESOLITE, ModBlocks.LESOLITE_ORE);
                List<ItemLike> BOE_FRAYGLASS_ITEMS = List.of(ModItems.FRAYGLASS, ModItems.FRAYGLASS_SHARD,  ModBlocks.FRAYGLASS_LEAVES,ModBlocks.FRAYGLASS_WILLOW_LOG, ModBlocks.FRAYGLASS_LEAVES, ModBlocks.FRAYGLASS_WILLOW_WOOD_PLANKS );
                List<ItemLike> BOE_REALMGLASS_ITEMS = List.of(ModItems.REALMGLASS, ModItems.REALMGLASS_SHARD);



                List<ItemLike> BOE_ELSEWHERE_WOOD_BLOCKS = List.of(ModBlocks.ELSEWHERE_LEAVES, ModBlocks.ELSEWHERE_WOOD, ModBlocks.ELSEWHERE_WOOD_PLANKS);

                oreSmelting(BOE_LESOLITE_ITEMS, RecipeCategory.MISC, CookingBookCategory.BLOCKS,
                        ModItems.LESOLITE, 4.0f, 200, "lesolite");
                oreBlasting(BOE_LESOLITE_ITEMS, RecipeCategory.MISC, CookingBookCategory.BLOCKS,
                        ModItems.LESOLITE, 8.0f, 100, "lesolite");

                shaped(RecipeCategory.MISC, ModItems.LESOLITE_POOR_LENS)
                        .pattern("RLR")
                        .pattern("LLL")
                        .pattern("RLR")
                        .define('R', Items.BLAZE_ROD )
                        .define('L', ModItems.LESOLITE)
                        .unlockedBy(getHasName(ModItems.LESOLITE), has(ModItems.LESOLITE))
                        .group("lesolite")
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.REALM_REWINDER)
                        .pattern("RLR")
                        .pattern("LTL")
                        .pattern("RLR")
                        .define('R', ModItems.ELSEWHERE_GLASS_SHARD )
                        .define('L', ModItems.ELSEWHERE_GLASS)
                        .define('T', ModItems.REALMGLASS)
                        .unlockedBy(getHasName(ModItems.REALMGLASS), has(ModItems.REALMGLASS))
                        .group("realmglass_stopwatch")
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.WEAVERIPPER)
                        .pattern(" LR")
                        .pattern("LTL")
                        .pattern("RL ")
                        .define('R', ModItems.ELSEWHERE_GLASS )
                        .define('L', ModItems.ELSEWHERE_GLASS_SHARD)
                        .define('T', ModItems.FRAYGLASS)
                        .unlockedBy(getHasName(ModItems.FRAYGLASS), has(ModItems.FRAYGLASS))
                        .group("weaveripper")
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.REALMBREAKER)
                        .pattern("RR")
                        .pattern("TR")
                        .pattern("T ")
                        .define('R', ModItems.REALMGLASS )
                        .define('T', ModItems.ELSEWHERE_GLASS)
                        .unlockedBy(getHasName(ModItems.REALMGLASS_SHARD), has(ModItems.REALMGLASS_SHARD))
                        .group("realmbreaker")
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.FRAYBLADE)
                        .pattern("R")
                        .pattern("R")
                        .pattern("T")
                        .define('R', ModItems.FRAYGLASS )
                        .define('T', ModItems.ELSEWHERE_GLASS)
                        .unlockedBy(getHasName(ModItems.FRAYGLASS_SHARD), has(ModItems.FRAYGLASS_SHARD))
                        .group("frayblade")
                        .save(output);


                shaped(RecipeCategory.MISC, ModBlocks.ELSEWHERE_BARRIER.asItem())
                        .pattern("RL")
                        .pattern("LR")
                        .define('L', ModItems.LESOLITE)
                        .define('R', ItemTags.STONE_BRICKS)
                        .unlockedBy(getHasName(ModItems.LESOLITE), has(ModItems.LESOLITE))
                        .group("barrier")
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.FRAYGLASS_WILLOW_WOOD.asItem())
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', ModBlocks.FRAYGLASS_WILLOW_LOG)
                        .unlockedBy(getHasName(ModBlocks.FRAYGLASS_WILLOW_LOG), has(ModBlocks.FRAYGLASS_WILLOW_LOG))
                        .group("frayglass_wood_wood")
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD.asItem())
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', ModBlocks.GILDED_FRAYGLASS_WILLOW_LOG)
                        .unlockedBy(getHasName(ModBlocks.FRAYGLASS_WILLOW_LOG), has(ModBlocks.FRAYGLASS_WILLOW_LOG))
                        .group("frayglass_wood_wood")
                        .save(output);


                shapeless(RecipeCategory.MISC, Items.DIAMOND, 1) // You can also specify an int to produce more than one
                        .requires(ModItems.LESOLITE,9) // You can also specify an int to require more than one, or a tag to accept multiple things
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.LESOLITE), has(ModItems.LESOLITE))
                        .save(output, "lesolite_to_diamond");


                shapeless(RecipeCategory.MISC, ModItems.REALMGLASS, 1) // You can also specify an int to produce more than one
                        .requires(ModItems.REALMGLASS_SHARD,9) // You can also specify an int to require more than one, or a tag to accept multiple things
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.REALMGLASS_SHARD), has(ModItems.REALMGLASS_SHARD))
                        .save(output, "realmglass");


                shapeless(RecipeCategory.MISC, ModItems.FRAYGLASS, 1) // You can also specify an int to produce more than one
                        .requires(ModItems.FRAYGLASS_SHARD,9) // You can also specify an int to require more than one, or a tag to accept multiple things
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.FRAYGLASS_SHARD), has(ModItems.FRAYGLASS_SHARD))
                        .save(output, "frayglass");


                shapeless(RecipeCategory.MISC, ModItems.ELSEWHERE_GLASS, 1) // You can also specify an int to produce more than one
                        .requires(ModItems.ELSEWHERE_GLASS_SHARD,9) // You can also specify an int to require more than one, or a tag to accept multiple things
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.ELSEWHERE_GLASS_SHARD), has(ModItems.ELSEWHERE_GLASS_SHARD))
                        .save(output, "elsewhere_glass");


                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD_PLANKS, 3) // You can also specify an int to produce more than one
                        .requires(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD) // You can also specify an int to require more than one, or a tag to accept multiple things
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD), has(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD))
                        .save(output, "gilded_frayglass_willow_wood_to_planks");


                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD_PLANKS, 4) // You can also specify an int to produce more than one
                        .requires(ModBlocks.GILDED_FRAYGLASS_WILLOW_LOG) // You can also specify an int to require more than one, or a tag to accept multiple things
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModBlocks.GILDED_FRAYGLASS_WILLOW_LOG), has(ModBlocks.GILDED_FRAYGLASS_WILLOW_LOG))
                        .save(output);


                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FRAYGLASS_WILLOW_WOOD_PLANKS, 3) // You can also specify an int to produce more than one
                        .requires(ModBlocks.FRAYGLASS_WILLOW_WOOD) // You can also specify an int to require more than one, or a tag to accept multiple things
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModBlocks.FRAYGLASS_WILLOW_WOOD), has(ModBlocks.FRAYGLASS_WILLOW_WOOD))
                        .save(output, "frayglass_willow_wood_to_planks");


                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FRAYGLASS_WILLOW_WOOD_PLANKS, 4) // You can also specify an int to produce more than one
                        .requires(ModBlocks.FRAYGLASS_WILLOW_LOG) // You can also specify an int to require more than one, or a tag to accept multiple things
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModBlocks.FRAYGLASS_WILLOW_LOG), has(ModBlocks.FRAYGLASS_WILLOW_LOG))
                        .save(output);


                //planksFromLogs(ModBlocks.ELSEWHERE_WOOD_PLANKS, ModTags.Items.ELSEWHERE_WOOD_BLOCKS, 4);

                 shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELSEWHERE_WOOD_PLANKS, 4) // You can also specify an int to produce more than one
                        .requires(ModBlocks.ELSEWHERE_WOOD) // You can also specify an int to require more than one, or a tag to accept multiple things
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModBlocks.ELSEWHERE_WOOD), has(ModBlocks.ELSEWHERE_WOOD))
                        .save(output);
            }

        };
    }

    @Override
    public String getName() {
        return "BOE Recipes";
    }
}
