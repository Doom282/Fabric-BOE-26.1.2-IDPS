package net.doomxd.boe.item.custom;

import net.doomxd.boe.effect.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class RealmglassItem extends Item {
    int d;
    public RealmglassItem(Properties properties, int duration) {
        super(properties);
        d = duration;
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if(owner instanceof LivingEntity livingEntity)
        {
            livingEntity.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 3));
            if(!livingEntity.hasEffect(ModEffects.SHIFTED))
            {
                if(level.getRandom().nextInt(0,d) >=d-1)
                {
                    itemStack.shrink(1);
                    BlockPos pos = owner.blockPosition();
                    level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 0.5f, 1);
                }
            }

        }
    }
}
