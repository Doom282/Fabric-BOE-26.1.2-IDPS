package net.doomxd.boe.effect;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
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
                for(int i = 0; i < 21; ++i) {
                serverLevel.addParticle(ParticleTypes.TRIAL_OMEN,
                        livingEntity.getX() + Math.random(),
                        livingEntity.getY() + Math.random(),
                        livingEntity.getZ() + Math.random(),

                        Math.random() - 0.5,
                        Math.random() - 0.5,
                        Math.random() - 0.5);
            }

                livingEntity.hurtServer(serverLevel, mob.damageSources().magic(), 0.25f*(amplification+1));
                mob.heal(0.25f*(amplification+1));
            }
        }
        return super.applyEffectTick(serverLevel, mob, amplification);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }
}
