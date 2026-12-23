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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;

public class LeechingItem extends Item {
    MobEffectInstance siphon;
    MobEffectInstance siphon2;

    public LeechingItem(Properties properties, int tier) {
        super(properties);
        siphon = new MobEffectInstance(ModEffects.SIPHONING, 60, tier, true, true);

        //nyoom = new MobEffectInstance(MobEffects.SPEED, 3, 30, true, false);
    }

    public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
        player.addEffect(siphon);
        player.getCooldowns().addCooldown(player.getItemInHand(hand), 99999999);
        player.playSound(SoundEvents.ENDERMAN_SCREAM, 1.0F, 1.0F);
        level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDERMAN_SCREAM, SoundSource.PLAYERS, 1.0F, 1.0F);

        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
            attacker.addEffect(new MobEffectInstance(ModEffects.SIPHONING, 11, 0, true, true));
            if(attacker.level() instanceof ServerLevel serverLevel)
            {
                attacker.hurtServer(serverLevel, ModDamageTypes.create(serverLevel, ModDamageTypes.FRAY), 2f);
            }
            if(attacker instanceof ServerPlayer serverPlayer)
            {
                float hp= serverPlayer.getHealth();
                serverPlayer.getCooldowns().addCooldown(itemStack, (int) hp*20);
            }

    }

    //livingEntity.addEffect(nyoom);
}

