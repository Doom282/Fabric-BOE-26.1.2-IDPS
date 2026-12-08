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
    public ElsewhereglassItem(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if(owner instanceof LivingEntity livingEntity && level.getRandom().nextInt(0,24) >=22)
        {
            int style = 2;
            itemStack.shrink(1);
            if(livingEntity.hasEffect(ModEffects.SHIFTED))
            {
                style = 1;
            }
            if(livingEntity instanceof ServerPlayer serverPlayer)
            {
                if(style ==1)
                {
                    serverPlayer.addItem(new ItemStack(ModItems.REALMGLASS_SHARD, 1));
                    serverPlayer.addEffect(new MobEffectInstance(MobEffects.WITHER,20,2));
                }
                else {
                    serverPlayer.addItem(new ItemStack(ModItems.FRAYGLASS_SHARD, 1));
                    serverPlayer.addEffect(new MobEffectInstance(MobEffects.POISON,20,2));

                }
            }
        }
    }
}
