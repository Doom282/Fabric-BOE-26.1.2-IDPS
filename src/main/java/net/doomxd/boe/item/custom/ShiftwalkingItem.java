package net.doomxd.boe.item.custom;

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
    MobEffectInstance shift;
    MobEffectInstance nyoom;
    MobEffectInstance ouchie;
    MobEffectInstance jump;

    public ShiftwalkingItem(Properties properties, int tier) {
        super(properties);
        shift = new MobEffectInstance(ModEffects.SHIFTED, -1, tier, true, true);
        nyoom = new MobEffectInstance(MobEffects.SPEED, 5, 20, false, false);
        jump = new MobEffectInstance(MobEffects.JUMP_BOOST, 5, 1, false, false);
        ouchie = new MobEffectInstance(MobEffects.WITHER, 40, 0, false, false);
        //nyoom = new MobEffectInstance(MobEffects.SPEED, 3, 30, true, false);
    }
    public int getUseDuration(final ItemStack itemStack, final LivingEntity user) {
        return 1200;
    }

    public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
        player.addEffect(shift);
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

        return ItemUtils.startUsingInstantly(level, player, hand);
    }



    public ItemStack finishUsingItem(final ItemStack itemStack, final Level level, final LivingEntity entity) {
        this.stopUsing(entity);
        entity.removeEffect(ModEffects.SHIFTED);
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
        entity.removeEffect(ModEffects.SHIFTED);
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
            player.getCooldowns().addCooldown(itemStack, 60);
        }
        entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 50, 1, false, true));
        entity.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
        level.playSound(entity, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);

        return true;
    }

    private void stopUsing(final LivingEntity entity) {
        entity.removeEffect(ModEffects.SHIFTED);
        entity.addEffect(nyoom);
        entity.addEffect(jump);
        entity.addEffect(ouchie);
        //entity.addEffect(nyoom);
    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack itemStack, int ticksRemaining) {
        entity.addEffect(nyoom);
        entity.addEffect(jump);
        entity.addEffect(ouchie);
        if(entity instanceof ServerPlayer serverPlayer)
        {
            serverPlayer.hurtServer(serverPlayer.level(), ModDamageTypes.create(entity.level(), ModDamageTypes.FRAY), 0.5F);
        }
        //livingEntity.addEffect(nyoom);
    }
}
