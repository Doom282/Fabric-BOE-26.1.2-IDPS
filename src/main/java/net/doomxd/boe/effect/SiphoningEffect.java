package net.doomxd.boe.effect;

import net.doomxd.boe.datagen.ModDamageTypes;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class SiphoningEffect extends MobEffect {
    protected SiphoningEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    protected SiphoningEffect(MobEffectCategory category, int color, ParticleOptions particleOptions) {
        super(category, color, particleOptions);
    }



    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        AABB boundingbox = mob.getBoundingBox().inflate(5);
        List<Entity> entities = serverLevel.getEntities(mob, boundingbox);
        for(int i = 0; i < 21; ++i) {
            serverLevel.addParticle(ParticleTypes.ENCHANT,
                    mob.getX() + Math.random(),
                    mob.getY() + Math.random(),
                    mob.getZ() + Math.random(),

                    Math.random() - 0.5,
                    Math.random() - 0.5,
                    Math.random() - 0.5);
        }
        for(Entity entity : entities)
        {
            if(entity instanceof LivingEntity livingEntity)
            {
                for(int i = 0; i < 2; ++i) {
                    serverLevel.sendParticles(ParticleTypes.TRIAL_OMEN,
                            livingEntity.getX(),
                            livingEntity.getY() ,
                            livingEntity.getZ(),
                            1,

                            Math.random()*5 -2.5,
                            Math.random()*5 -2.5,
                            Math.random()*5 -2.5,
                            Math.random()*5 -2.5);
                }
                livingEntity.hurtServer(serverLevel, ModDamageTypes.create(entity.level(), ModDamageTypes.FRAY), 0.25f*(amplification+1));
                if(mob.getHealth()<=12 - 0.1f*(amplification+1))
                {

                    mob.heal(0.1f*(amplification+1));
                }
            }
        }
        if(!entities.isEmpty())
        {
            serverLevel.playSound(null, mob.getX(), mob.getY(), mob.getZ(), SoundEvents.SOUL_ESCAPE, SoundSource.PLAYERS, 0.5F, 1F);

        }
        return super.applyEffectTick(serverLevel, mob, amplification);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }
}
