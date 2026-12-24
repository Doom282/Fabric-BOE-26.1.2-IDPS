package net.doomxd.boe.item.custom;

import net.doomxd.boe.attachment.ModAttachments;
import net.doomxd.boe.componet.ModComponents;
import net.doomxd.boe.datagen.ModDamageTypes;
import net.doomxd.boe.effect.ModEffects;
import net.doomxd.boe.enchantment.ModEnchantmentEffects;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;

public class ShiftwalkingItem extends Item {
    MobEffectInstance nyoom;
    MobEffectInstance ouchie;
    MobEffectInstance jump;
    int tier;

    public ShiftwalkingItem(Properties properties, int tier) {
        super(properties);
        this.tier = tier;
        nyoom = new MobEffectInstance(MobEffects.SPEED, 5, 20, false, false);
        jump = new MobEffectInstance(MobEffects.JUMP_BOOST, 5, 1, false, false);
        ouchie = new MobEffectInstance(MobEffects.WITHER, 40, 0, false, false);
        //nyoom = new MobEffectInstance(MobEffects.SPEED, 3, 30, true, false);
    }
    public int getUseDuration(final ItemStack itemStack, final LivingEntity user) {
        return 1200;
    }

    public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
        if(!player.hasEffect(ModEffects.SHIFTED)) {
            player.setAttached(ModAttachments.SHOULD_CLEAR, true);
            player.getItemInHand(hand).set(ModComponents.DANCER_HOLDING_TIME_COMPONET, 1.0);
            player.addEffect(new MobEffectInstance(ModEffects.SHIFTED, 600, tier, true, true));
            player.getCooldowns().addCooldown(player.getItemInHand(hand), 30);
            player.getItemInHand(hand).set(ModComponents.STOPWATCH_POS_Y_COMPONENT, player.getY());
            player.getItemInHand(hand).set(ModComponents.STOPWATCH_POS_Z_COMPONENT, player.getZ());
            player.awardStat(Stats.ITEM_USED.get(this));
            for (int i = 0; i < 18; i++) {
                level.addParticle(ParticleTypes.PORTAL,
                        player.getX() + Math.random(),
                        player.getY() + Math.random(),
                        player.getZ() + Math.random(),

                        Math.random() - 0.5,
                        Math.random() - 0.5,
                        Math.random() - 0.5);
            }
            player.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
            level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);

        }
        else {

            player.setAttached(ModAttachments.SHOULD_CLEAR, false);
        }
        return ItemUtils.startUsingInstantly(level, player, hand);
    }



    public ItemStack finishUsingItem(final ItemStack itemStack, final Level level, final LivingEntity entity) {
        this.stopUsing(entity);
        entity.addEffect(nyoom);
        entity.addEffect(jump);
        entity.addEffect(ouchie);
        //entity.addEffect(nyoom);

        for (int i = 0; i < 18; i++) {
            level.addParticle(ParticleTypes.PORTAL,
                    entity.getX() + Math.random(),
                    entity.getY() + Math.random(),
                    entity.getZ() + Math.random(),

                    Math.random() - 0.5,
                    Math.random() - 0.5,
                    Math.random() - 0.5);
        }
        entity.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
        level.playSound(entity, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);

        return itemStack;
    }

    public boolean releaseUsing(final ItemStack itemStack, final Level level, final LivingEntity entity, final int remainingTime) {
        this.stopUsing(entity);
        if(Boolean.TRUE.equals(entity.getAttached(ModAttachments.SHOULD_CLEAR))) {
            entity.removeEffect(ModEffects.SHIFTED);
        }
        entity.addEffect(nyoom);
        entity.addEffect(jump);
        entity.addEffect(ouchie);
        for (int i = 0; i < 18; i++) {
            level.addParticle(ParticleTypes.PORTAL,
                    entity.getX() + Math.random(),
                    entity.getY() + Math.random(),
                    entity.getZ() + Math.random(),

                    Math.random() - 0.5,
                    Math.random() - 0.5,
                    Math.random() - 0.5);
        }
        if(entity instanceof ServerPlayer player) {
            player.getCooldowns().addCooldown(itemStack, 300);
        }
        if(itemStack.get(ModComponents.DANCER_HOLDING_TIME_COMPONET)>30) {
            entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20, 1, false, true));
            entity.addEffect(new MobEffectInstance(ModEffects.FRAYING, 70, 5, false, true));
            itemStack.set(ModComponents.DANCER_RISK_COMPONET, 1.0);
        }
        itemStack.set(ModComponents.DANCER_HOLDING_TIME_COMPONET, 0.0);
        entity.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
        level.playSound(entity, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);

        return true;
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        if(itemStack.get(ModComponents.DANCER_RISK_COMPONET)== null) {
            itemStack.set(ModComponents.DANCER_RISK_COMPONET, 0.0);
        }
        else if(itemStack.get(ModComponents.DANCER_RISK_COMPONET)>0) {
            itemStack.set(ModComponents.DANCER_RISK_COMPONET, 0.0);
            attacker.addEffect(new MobEffectInstance(ModEffects.SHIFTED, 30, 0, false, true));
            attacker.removeEffect(ModEffects.FRAYING);
            if(attacker instanceof ServerPlayer player) {
                player.getCooldowns().removeCooldown(player.getCooldowns().getCooldownGroup(itemStack));
            }
        }
    }

    private void stopUsing(final LivingEntity entity) {

        entity.addEffect(nyoom);
        entity.addEffect(jump);
        entity.addEffect(ouchie);
        //entity.addEffect(nyoom);
    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack itemStack, int ticksRemaining) {
        itemStack.set(ModComponents.DANCER_HOLDING_TIME_COMPONET, itemStack.get(ModComponents.DANCER_HOLDING_TIME_COMPONET)+1);
        entity.addEffect(nyoom);
        entity.addEffect(jump);
        entity.addEffect(ouchie);
        if(entity instanceof ServerPlayer serverPlayer && itemStack.get(ModComponents.DANCER_HOLDING_TIME_COMPONET)>60)
        {
            serverPlayer.hurtServer(serverPlayer.level(), ModDamageTypes.create(entity.level(), ModDamageTypes.FRAY), 3F);
        }
        //livingEntity.addEffect(nyoom);
    }
}
