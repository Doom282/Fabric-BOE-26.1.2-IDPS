package net.doomxd.boe.toolmaterial;

import net.doomxd.boe.BeyondOnesEyes;
import net.doomxd.boe.datagen.ModItemTagsProvider;
import net.doomxd.boe.tags.ModTags;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;

public class ModToolMaterials {

    public static final ToolMaterial REALMGLASS_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, // incorrect blocks for drops
            20000, // durability
            5.0F, // speed
            0F, // attack damage bonus
            22, // enchantment value
            ModTags.Items.REPAIRS_REALMGLASS// repair items
    );
    public static void registerToolMaterials() {}
}
