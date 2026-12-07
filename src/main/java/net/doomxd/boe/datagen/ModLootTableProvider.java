package net.doomxd.boe.datagen;

import net.doomxd.boe.block.ModBlocks;
import net.doomxd.boe.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootSubProvider {

    protected static final float[] NORMAL_LEAVES_SAPLING_CHANCES = new float[]{0.05F, 0.0625F, 0.083333336F, 0.1F};
    private static final float[] NORMAL_LEAVES_STICK_CHANCES = new float[]{0.02F, 0.022222223F, 0.025F, 0.033333335F, 0.1F};


    public ModLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        //dropSelf();
        dropWhenSilkTouch(ModBlocks.ELSEWHERE_LEAVES);
        dropSelf(ModBlocks.ELSEWHERE_WOOD_PLANKS);
        dropSelf(ModBlocks.ELSEWHERE_WOOD);
        dropSelf(ModBlocks.FRAYGLASS_WILLOW_SAPLING);
        dropSelf(ModBlocks.GILDED_FRAYGLASS_WILLOW_SAPLING);
        dropSelf(ModBlocks.ELSEWHERE_WOOD_SAPLING);
        dropSelf(ModBlocks.FRAYGLASS_WILLOW_WOOD);
        dropSelf(ModBlocks.FRAYGLASS_WILLOW_LOG);
        dropSelf(ModBlocks.FRAYGLASS_WILLOW_WOOD_PLANKS);
        dropSelf(ModBlocks.GILDED_FRAYGLASS_WILLOW_LOG);
        dropSelf(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD_PLANKS);
        dropSelf(ModBlocks.GILDED_FRAYGLASS_WILLOW_WOOD);
        dropOther(ModBlocks.FRAYGLASS_LEAVES, ModItems.ELSEWHERE_GLASS_SHARD);

        //dropSelf(ModBlocks.ELSEWHERE_BARRIER);
        //add(ModBlocks.ELSEWHERE_LEAVES, createManyOreDrops(ModBlocks.ELSEWHERE_LEAVES, ModBlocks.ELSEWHERE_WOOD_SAPLING.asItem(), 0, 1));
        //add(ModBlocks.LESOLITE_ORE, createOreDrop(ModBlocks.LESOLITE_ORE, ModItems.LESOLITE));
        add(ModBlocks.ELSEWHERE_LEAVES,  createElsewhereLeavesDrops(ModItems.LESOLITE, ModBlocks.ELSEWHERE_LEAVES, ModBlocks.ELSEWHERE_WOOD_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        //add(ModBlocks.FRAYGLASS_LEAVES,  createElsewhereLeavesDrops(ModItems.FRAYGLASS_SHARD, ModBlocks.FRAYGLASS_LEAVES, ModBlocks.FRAYGLASS_WILLOW_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        add(ModBlocks.LESOLITE_ORE, createManyOreDrops(ModBlocks.LESOLITE_ORE, ModItems.LESOLITE, 2, 3));
        add(ModBlocks.POTTED_ELSEWHERE_WOOD_SAPLING, block -> createPotFlowerItemTable(ModBlocks.ELSEWHERE_WOOD_SAPLING));

        add(ModBlocks.POTTED_FRAYGLASS_WILLOW_SAPLING, block -> createPotFlowerItemTable(ModBlocks.FRAYGLASS_WILLOW_SAPLING));

        add(ModBlocks.GILDED_POTTED_FRAYGLASS_WILLOW_SAPLING, block -> createPotFlowerItemTable(ModBlocks.GILDED_FRAYGLASS_WILLOW_SAPLING));
    }

    public LootTable.Builder createManyOreDrops(final Block block, Item item, float mindrops, float maxdrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block, (LootPoolEntryContainer.Builder)this
                .applyExplosionDecay(block, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(mindrops, maxdrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));

    }

    public LootTable.Builder createElsewhereLeavesDrops(Item item, final Block original, final Block sapling, final float... saplingChances) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createWeirdLeavesDrops(item, original, sapling, saplingChances).withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).when(this.doesNotHaveShearsOrSilkTouch()).add(((LootPoolSingletonContainer.Builder)this.applyExplosionCondition(original, LootItem.lootTableItem(ModItems.LESOLITE))).when(BonusLevelTableCondition.bonusLevelFlatChance(enchantments.getOrThrow(Enchantments.FORTUNE), new float[]{0.005F, 0.0055555557F, 0.00625F, 0.008333334F, 0.025F}))));
    }

    public LootTable.Builder createWeirdLeavesDrops(Item item, final Block original, final Block sapling, final float... saplingChances) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchOrShearsDispatchTable(original, ((LootPoolSingletonContainer.Builder)this.applyExplosionCondition(original, LootItem.lootTableItem(sapling))).when(BonusLevelTableCondition.bonusLevelFlatChance(enchantments.getOrThrow(Enchantments.FORTUNE), saplingChances))).withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).when(this.doesNotHaveShearsOrSilkTouch()).add(((LootPoolSingletonContainer.Builder)this.applyExplosionDecay(original, LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))).when(BonusLevelTableCondition.bonusLevelFlatChance(enchantments.getOrThrow(Enchantments.FORTUNE), NORMAL_LEAVES_STICK_CHANCES))));
    }
}
