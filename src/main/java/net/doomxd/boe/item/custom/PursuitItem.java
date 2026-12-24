package net.doomxd.boe.item.custom;

import net.doomxd.boe.componet.ModComponents;
import net.doomxd.boe.datagen.ModDamageTypes;
import net.doomxd.boe.effect.ModEffects;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;

public class PursuitItem extends Item {
    public PursuitItem(Properties properties) {
        super(properties);
    }


    @Override
    public InteractionResult use(Level level, Player p, InteractionHand hand) {
        if(p instanceof ServerPlayer player) {
            if (player.getLastHurtMob() != null) {
                LivingEntity enemy = player.getLastHurtMob();
                if (player.level().dimension() == enemy.level().dimension()) {
                    player.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                    player.getCooldowns().addCooldown(player.getItemInHand(hand), 700);
                    player.addEffect(new MobEffectInstance(ModEffects.SHIFTED, 30,0));
                    if(player instanceof ServerPlayer player1)
                    {
                        player1.hurtServer(player1.level(), ModDamageTypes.create(player1.level(), ModDamageTypes.FRAY), 3F);
                    }
                    player.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                    level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
                    level.playSound(player, enemy.getX(), enemy.getY(), enemy.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
                    if(player instanceof ServerPlayer serverPlayer)
                    {
                        for(int i = 0; i < 21; ++i)
                        {
                            serverPlayer.level().sendParticles(ParticleTypes.PORTAL,
                                    serverPlayer.getX(),
                                    serverPlayer.getY(),
                                    serverPlayer.getZ(),
                                    1,

                                    Math.random() - .5,
                                    Math.random() - .5,
                                    Math.random() - .5,
                                    Math.random() - 0.5);

                            serverPlayer.level().sendParticles(ParticleTypes.PORTAL,
                                    enemy.getX(),
                                    enemy.getY(),
                                    enemy.getZ(),
                                    1,

                                    Math.random() - .5,
                                    Math.random() - .5,
                                    Math.random() - .5,
                                    Math.random() - 0.5);
                        }
                    }
                }
                player.resetFallDistance();
                player.teleportTo(enemy.getX(), enemy.getY(), enemy.getZ());
                return InteractionResult.SUCCESS;
        }


        }
        return InteractionResult.FAIL;
        }
    }
