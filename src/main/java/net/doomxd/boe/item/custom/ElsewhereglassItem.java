package net.doomxd.boe.item.custom;

import net.doomxd.boe.effect.ModEffects;
import net.doomxd.boe.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class ElsewhereglassItem extends Item {
    int d;
    public ElsewhereglassItem(Properties properties, int duration) {
        super(properties);
        d = duration;
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if(owner instanceof LivingEntity livingEntity)
        {

            if(livingEntity.hasEffect(ModEffects.SHIFTED))
            {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 2));
            }
            else
            {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 2));
            }
        }

        if(level.getRandom().nextInt(1, d) >=d-1) {
            if (owner instanceof ServerPlayer serverPlayer) {
                if (serverPlayer.hasEffect(ModEffects.SHIFTED)) {
                    serverPlayer.addItem(new ItemStack(ModItems.REALMGLASS_SHARD));
                    itemStack.shrink(1);
                } else {
                    serverPlayer.addItem(new ItemStack(ModItems.FRAYGLASS_SHARD));
                    itemStack.shrink(1);
                }
            }
        }
    }
}
