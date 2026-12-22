package net.doomxd.boe.item.custom;

import net.doomxd.boe.datagen.ModDamageTypes;
import net.doomxd.boe.effect.ModEffects;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class SiphoningItem extends Item {
    MobEffectInstance siphon;
    MobEffectInstance nyoom;
    MobEffectInstance ouchie;
    static int wait = 0;

    public SiphoningItem(Properties properties, int tier) {
        super(properties);
        siphon = new MobEffectInstance(ModEffects.SIPHONING, -1, tier, true, true);
        nyoom = new MobEffectInstance(MobEffects.SPEED, 5, 40, false, false);
        ouchie = new MobEffectInstance(MobEffects.WITHER, 40, 0, false, false);
        //nyoom = new MobEffectInstance(MobEffects.SPEED, 3, 30, true, false);
    }
    public int getUseDuration(final ItemStack itemStack, final LivingEntity user) {
        return 1200;
    }

    public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
        player.addEffect(siphon);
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
        player.playSound(SoundEvents.ENDERMAN_SCREAM, 1.0F, 1.0F);
        level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDERMAN_SCREAM, SoundSource.PLAYERS, 1.0F, 1.0F);

        return ItemUtils.startUsingInstantly(level, player, hand);
    }



    public ItemStack finishUsingItem(final ItemStack itemStack, final Level level, final LivingEntity entity) {
        this.stopUsing(entity);
        entity.removeEffect(ModEffects.SIPHONING);
        entity.addEffect(nyoom);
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
        entity.playSound(SoundEvents.ENDERMAN_SCREAM, 1.0F, 1.0F);
        level.playSound(entity, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.ENDERMAN_SCREAM, SoundSource.PLAYERS, 1.0F, 1.0F);

        return itemStack;
    }

    public boolean releaseUsing(final ItemStack itemStack, final Level level, final LivingEntity entity, final int remainingTime) {
        this.stopUsing(entity);
        entity.addEffect(nyoom);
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
        entity.playSound(SoundEvents.ENDERMAN_SCREAM, 1.0F, 1.0F);
        level.playSound(entity, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.ENDERMAN_SCREAM, SoundSource.PLAYERS, 1.0F, 1.0F);
        entity.removeEffect(ModEffects.SIPHONING);
        return true;
    }

    private void stopUsing(final LivingEntity entity) {
        entity.addEffect(nyoom);
        entity.addEffect(ouchie);
        entity.removeEffect(ModEffects.SIPHONING);
        //entity.addEffect(nyoom);
    }


    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owne, @Nullable EquipmentSlot slot) {
        if(owne instanceof LivingEntity owner) {
            if (owner.hasEffect(ModEffects.SIPHONING) && (slot == EquipmentSlot.MAINHAND || slot == EquipmentSlot.OFFHAND)) {
                for(int i = 0; i < 21; ++i) {
                    owner.level().addParticle(ParticleTypes.ENCHANT,
                            owner.getX() + Math.random(),
                            owner.getY() + Math.random(),
                            owner.getZ() + Math.random(),

                            Math.random() - 0.5,
                            Math.random() - 0.5,
                            Math.random() - 0.5);
                }
            }
        }

    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack itemStack, int ticksRemaining) {
        entity.addEffect(nyoom);
        entity.addEffect(ouchie);
        if(entity instanceof ServerPlayer serverPlayer)
        {
            serverPlayer.hurtServer(serverPlayer.level(), ModDamageTypes.create(entity.level(), ModDamageTypes.FRAY), 0.5F);
            for(int i = 0; i < 21; ++i) {
                serverPlayer.level().addParticle(ParticleTypes.ENCHANT,
                        serverPlayer.getX() + Math.random(),
                        serverPlayer.getY() + Math.random(),
                        serverPlayer.getZ() + Math.random(),

                        Math.random() - 0.5,
                        Math.random() - 0.5,
                        Math.random() - 0.5);
            }
        }

        //livingEntity.addEffect(nyoom);
    }
}
