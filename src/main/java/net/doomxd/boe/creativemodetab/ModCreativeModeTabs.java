package net.doomxd.boe.creativemodetab;

import net.doomxd.boe.BeyondOnesEyes;
import net.doomxd.boe.block.ModBlocks;
import net.doomxd.boe.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab BOE_ITEMS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(BeyondOnesEyes.MOD_ID, "boe_items"),
    FabricCreativeModeTab.builder().icon(()-> new ItemStack(ModItems.LESOLITE))
            .title(Component.translatable("creativemodetab.beyond_ones_eyes.boe_items"))
            .displayItems((parameters, output) -> {
                output.accept(ModItems.LESOLITE);
                output.accept(ModItems.LESOLITE_POOR_LENS);
                output.accept(ModBlocks.LESOLITE_ORE);
                output.accept(ModBlocks.ELSEWHERE_WOOD_PLANKS);
                output.accept(ModBlocks.ELSEWHERE_WOOD);
                output.accept(ModBlocks.ELSEWHERE_LEAVES);
                output.accept(ModBlocks.FRAYGLASS_WILLOW_SAPLING);
                output.accept(ModBlocks.GILDED_FRAYGLASS_WILLOW_SAPLING);
                output.accept(ModBlocks.ELSEWHERE_WOOD_SAPLING);
                output.accept(ModBlocks.ELSEWHERE_BARRIER);
                output.accept(ModBlocks.FRAYGLASS_LEAVES);
                output.accept(ModBlocks.FRAYGLASS_WILLOW_WOOD);
                output.accept(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD_PLANKS);
                output.accept(ModItems.FRAYGLASS_SHARD);
                output.accept(ModItems.FRAYGLASS);
                output.accept(ModItems.REALMGLASS);
                output.accept(ModItems.REALMGLASS_SHARD);
                output.accept(ModItems.ELSEWHERE_GLASS_SHARD);
                output.accept(ModItems.ELSEWHERE_GLASS);
                output.accept(ModBlocks.FRAYGLASS_WILLOW_WOOD_PLANKS);
                output.accept(ModBlocks.FRAYGLASS_WILLOW_LOG);
                output.accept(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD);
                output.accept(ModBlocks.GILDED_FRAYGLASS_WILLOW_LOG);
                output.accept(ModBlocks.FRAYING_FERN_BLOCK);
                output.accept(ModItems.REALM_REWINDER);
                output.accept(ModItems.REALMBREAKER);
                output.accept(ModItems.FRAYBLADE);
                output.accept(ModItems.HARVESTERS_SCYTHE);
                output.accept(ModItems.REALMDANCER);
                output.accept(ModItems.WEAVERIPPER);
            }).build());

    public static void registerModCreativeModeTabs()
    {
        BeyondOnesEyes.LOGGER.info("Registering creative mode tabs for " + BeyondOnesEyes.MOD_ID);
    }
}
