package net.doomxd.boe.item.custom;

import net.doomxd.boe.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class FraybladeItem extends Item {
    public FraybladeItem(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        if(mob.hasEffect(ModEffects.SHIFTED) && attacker.hasEffect(ModEffects.SHIFTED))
        {
            attacker.addEffect(new MobEffectInstance(ModEffects.FRAYING, 200, 3));

            mob.addEffect(new MobEffectInstance(ModEffects.FRAYING, 200, 5));
        }
    }
}
