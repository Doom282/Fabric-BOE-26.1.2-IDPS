package net.doomxd.boe.item;

import net.doomxd.boe.BeyondOnesEyes;
import net.doomxd.boe.block.custom.FrayingFernBlock;
import net.doomxd.boe.item.custom.*;
import net.doomxd.boe.toolmaterial.ModToolMaterials;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.UseEffects;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

public class ModItems {


    public static final Item REALMBREAKER = registerItem(
            "realmbreaker",properties -> new RealmbreakerItem(ModToolMaterials.REALMGLASS_TOOL_MATERIAL,14.0F, -3.5F, properties));
    public static final Item FRAYBLADE= registerItem(
            "frayblade",properties -> new FraybladeItem(properties.sword(ModToolMaterials.REALMGLASS_TOOL_MATERIAL,8.5F, -2.4F)));
    public static final Item HARVESTERS_SCYTHE= registerItem(
            "harvesters_scythe",properties -> new LeechingItem(properties.component(DataComponents.USE_EFFECTS, new UseEffects(true, false, 1.0F)).sword(ModToolMaterials.REALMGLASS_TOOL_MATERIAL,7F, -2.4F), 0));
    public static final Item REALMDANCER= registerItem(
            "realmdancer",properties -> new ShiftwalkingItem(properties.component(DataComponents.USE_EFFECTS, new UseEffects(true, false, 1.0F)).sword(ModToolMaterials.REALMGLASS_TOOL_MATERIAL,8.5F, -2.4F), 1));


    public static final Item LESOLITE = registerItem("lesolite", Item::new);
    public static final Item WEAVERIPPER = registerItem("weaveripper", properties -> new PursuitItem(properties.stacksTo(1)));
    public static final Item FRAYGLASS_SHARD = registerItem("frayglass_shard", properties -> new FrayglassItem(properties, 120));
    public static final Item FRAYGLASS= registerItem("frayglass", properties -> new FrayglassItem(properties, 500));
    public static final Item ELSEWHERE_GLASS_SHARD = registerItem("elsewhere_glass_shard", properties -> new ElsewhereglassItem(properties, 120));
    public static final Item ELSEWHERE_GLASS = registerItem("elsewhere_glass", properties -> new ElsewhereglassItem(properties, 500));
    public static final Item REALMGLASS_SHARD = registerItem("realmglass_shard", properties -> new RealmglassItem(properties, 120));
    public static final Item REALMGLASS= registerItem("realmglass", properties -> new RealmglassItem(properties, 500));
    public static final Item REALM_REWINDER= registerItem("realm_rewinder", properties -> new RewindItem(properties.stacksTo(1)));
    public static final Item LESOLITE_POOR_LENS = registerItem("lesolite_poor_lens", properties -> new LenseItem(properties.component(DataComponents.USE_EFFECTS, new UseEffects(true, false, 1.0F)).durability(32), 1));


    public static ResourceKey<Item> getRK(Item item)
    {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(BeyondOnesEyes.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM,
                        Identifier.fromNamespaceAndPath(BeyondOnesEyes.MOD_ID, name)))));
    }

    public static void registerModItems()
    {
        BeyondOnesEyes.LOGGER.info("Registering mod items for " + BeyondOnesEyes.MOD_ID);
        //use output.accept(ITEM_NAME) to add items
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(LESOLITE);
            output.accept(LESOLITE_POOR_LENS);
            output.accept(FRAYGLASS_SHARD);
            output.accept(FRAYGLASS);
        });
    }



}
