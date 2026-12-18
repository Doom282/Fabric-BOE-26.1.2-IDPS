package net.doomxd.boe.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.doomxd.boe.attachment.ModAttachments;
import net.doomxd.boe.effect.ModEffects;
import net.doomxd.boe.item.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
abstract class PlayerMixin extends Avatar {

    protected PlayerMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @ModifyReturnValue(method = "cannotAttack", at = @At("RETURN"))
    public boolean cannotAttack(boolean original, Entity entity)
    {
        if(entity instanceof LivingEntity entity1) {
            if (!entity1.hasAttached(ModAttachments.IS_SHIFTED)) {
                entity1.setAttached(ModAttachments.IS_SHIFTED, false);
            }
            if(!this.hasAttached(ModAttachments.IS_SHIFTED))
            {
                this.setAttached(ModAttachments.IS_SHIFTED, false);
            }
            boolean entityShifted = Boolean.TRUE.equals(entity1.getAttached(ModAttachments.IS_SHIFTED));
            boolean playerShifted = this.hasEffect(ModEffects.SHIFTED);
            boolean sameShift = entityShifted == playerShifted;
            if(!sameShift) {
                if(!entityShifted && playerShifted && this.getItemInHand(InteractionHand.MAIN_HAND).is(ModItems.REALMBREAKER)) {
                    this.addEffect(new MobEffectInstance(ModEffects.SHIFTED, 0, 0));
                    this.removeEffect(ModEffects.SHIFTED);
                    this.addEffect(new MobEffectInstance(ModEffects.FRAYING, 200, 4));
                    entity1.addEffect(new MobEffectInstance(ModEffects.FRAYING, 200, 4 ));
                    this.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                    this.level().playSound(this, this.getX(), this.getY(), this.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
                    for(int i = 0; i < 21; ++i) {
                        this.level().addParticle(ParticleTypes.PORTAL,
                                this.getX() + Math.random(),
                                this.getY() + Math.random(),
                                this.getZ() + Math.random(),

                                Math.random() - 0.5,
                                Math.random() - 0.5,
                                Math.random() - 0.5);

                    }
                    return false;
                }
                return true;
            }
        }
        return original;
    }
}
