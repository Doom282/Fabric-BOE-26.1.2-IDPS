package net.doomxd.boe.item.custom;

import net.doomxd.boe.componet.ModComponents;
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
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class LeechingItem extends Item {

    int tier;
    public LeechingItem(Properties properties, int tier) {
        super(properties);
        this.tier = tier;

        //nyoom = new MobEffectInstance(MobEffects.SPEED, 3, 30, true, false);
    }

    public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
        if(player instanceof ServerPlayer serverPlayer)
        {
            serverPlayer.addEffect(new MobEffectInstance(ModEffects.SIPHONING, 61, tier, true, true));
            serverPlayer.getItemInHand(hand).set(ModComponents.SCYTHE_COOLDOWN_COMPONET, 4000.0);
        }

        player.getCooldowns().addCooldown(player.getItemInHand(hand), 4000);
        player.playSound(SoundEvents.ENDERMAN_SCREAM, 1.0F, 1.0F);
        level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDERMAN_SCREAM, SoundSource.PLAYERS, 1.0F, 1.0F);
        return InteractionResult.SUCCESS;
    }


    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
            if(attacker.level() instanceof ServerLevel serverLevel)
            {
                if(attacker.getHealth()>6)
                {
                    attacker.hurtServer(serverLevel, ModDamageTypes.create(serverLevel, ModDamageTypes.FRAY), 2f);
                }
                else
                {
                    attacker.addEffect(new MobEffectInstance(ModEffects.SIPHONING, 11, 0, true, true));
                }

            }
            if(attacker instanceof ServerPlayer serverPlayer && serverPlayer.getCooldowns().getCooldownPercent(itemStack, 0f)!= 0)
            {
                if(itemStack.get(ModComponents.SCYTHE_COOLDOWN_COMPONET)==null)
                {
                    itemStack.set(ModComponents.SCYTHE_COOLDOWN_COMPONET, 4000.0);
                }

                float cool = (float) (serverPlayer.getCooldowns().getCooldownPercent(itemStack, 0f)*itemStack.get(ModComponents.SCYTHE_COOLDOWN_COMPONET));
                serverPlayer.getCooldowns().removeCooldown(serverPlayer.getCooldowns().getCooldownGroup(itemStack));
                int newcool = (int) (3*(cool/4));
                itemStack.set(ModComponents.SCYTHE_COOLDOWN_COMPONET, (double) newcool);
                serverPlayer.getCooldowns().addCooldown(itemStack,newcool);

            }

    }
}

