package net.doomxd.boe.item.custom;

import net.doomxd.boe.attachment.ModAttachments;
import net.doomxd.boe.effect.ModEffects;
import net.doomxd.boe.effect.ShiftedEffect;
import net.doomxd.boe.item.ModItems;
import net.doomxd.boe.utility.ModUtilityMethods;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;

public class RealmbreakerItem extends AxeItem {

    public RealmbreakerItem(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline, Properties properties) {
        super(material, attackDamageBaseline, attackSpeedBaseline, properties);
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        if (!mob.hasAttached(ModAttachments.IS_SHIFTED)) {
            mob.setAttached(ModAttachments.IS_SHIFTED, false);
        }
        if(!attacker.hasAttached(ModAttachments.IS_SHIFTED))
        {
            attacker.setAttached(ModAttachments.IS_SHIFTED, false);
        }
        boolean entityShifted = Boolean.TRUE.equals(mob.getAttached(ModAttachments.IS_SHIFTED));
        boolean playerShifted = attacker.hasEffect(ModEffects.SHIFTED);
        boolean sameShift = entityShifted == playerShifted;
        if(!sameShift) {
            if(!entityShifted && playerShifted && attacker.getItemInHand(InteractionHand.MAIN_HAND).is(ModItems.REALMBREAKER)) {
                ShiftedEffect.clearShifted(attacker);
                attacker.addEffect(new MobEffectInstance(ModEffects.FRAYING, 200, 4));
                mob.addEffect(new MobEffectInstance(ModEffects.FRAYING, 200, 4 ));
                attacker.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                attacker.level().playSound(attacker, attacker.getX(), attacker.getY(), attacker.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
                for(int i = 0; i < 21; ++i) {
                    attacker.level().addParticle(ParticleTypes.PORTAL,
                            attacker.getX() + Math.random(),
                            attacker.getY() + Math.random(),
                            attacker.getZ() + Math.random(),

                            Math.random() - 0.5,
                            Math.random() - 0.5,
                            Math.random() - 0.5);

                }
            }
        }
    }
}
