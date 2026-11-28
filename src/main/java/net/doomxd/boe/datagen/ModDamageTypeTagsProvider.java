package net.doomxd.boe.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;

import java.util.concurrent.CompletableFuture;

public class ModDamageTypeTagsProvider extends FabricTagsProvider<DamageType>{


    public ModDamageTypeTagsProvider(final FabricPackOutput output, final CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Registries.DAMAGE_TYPE, lookupProvider);
    }

    protected void addTags(final HolderLookup.Provider registries) {
        this.tag(DamageTypeTags.BYPASSES_ARMOR).add(ModDamageTypes.FRAY);
        this.tag(DamageTypeTags.BYPASSES_INVULNERABILITY).add(ModDamageTypes.FRAY);
        this.tag(DamageTypeTags.BYPASSES_ENCHANTMENTS).add(ModDamageTypes.FRAY);
        this.tag(DamageTypeTags.BYPASSES_SHIELD).add(ModDamageTypes.FRAY);
        this.tag(DamageTypeTags.BYPASSES_RESISTANCE).add(ModDamageTypes.FRAY);
    }
}
