package net.doomxd.boe.item.custom;

import net.doomxd.boe.componet.ModComponents;
import net.doomxd.boe.datagen.ModDamageTypes;
import net.doomxd.boe.effect.ModEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.data.worldgen.DimensionTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.portal.TeleportTransition;

import java.util.function.Consumer;

public class StopwatchItem extends Item {
    public StopwatchItem(Properties properties) {
        super(properties);
    }

/**
    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        builder.accept(Component.translatable("item.beyond_ones_eyes.realmglass_stopwatch.info").withStyle(ChatFormatting.GOLD));

    }
 **/

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        DimensionType dimensionType;
        int safety = 30;
        if(!player.isShiftKeyDown()) {
            level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.RESPAWN_ANCHOR_CHARGE, SoundSource.PLAYERS, 1.0F, 1.0F);
            for (int i = 0; i < 18; i++) {
                level.addParticle(ParticleTypes.END_ROD,
                        player.getX()+Math.random(),
                        player.getY()+Math.random(),
                        player.getZ()+Math.random(),

                        Math.random() - 0.5,
                        Math.random() - 0.5,
                        Math.random() - 0.5);
            }
            player.getItemInHand(hand).set(ModComponents.STOPWATCH_POS_X_COMPONENT, (int) player.getX());
            player.getItemInHand(hand).set(ModComponents.STOPWATCH_POS_Y_COMPONENT, (int) player.getY());
            player.getItemInHand(hand).set(ModComponents.STOPWATCH_POS_Z_COMPONENT, (int) player.getZ());
            if(level.dimension() == Level.OVERWORLD) {
                player.getItemInHand(hand).set(ModComponents.STOPWATCH_POS_DIM_COMPONENT, 1);
            }
            else if (level.dimension()==Level.NETHER) {
                player.getItemInHand(hand).set(ModComponents.STOPWATCH_POS_DIM_COMPONENT, 2);
            }
            else if (level.dimension()==Level.END) {
                player.getItemInHand(hand).set(ModComponents.STOPWATCH_POS_DIM_COMPONENT, 3);
            }
            return InteractionResult.SUCCESS;
        }
        //dimensionType == level.dimensionType()
        if(player.getItemInHand(hand).get(ModComponents.STOPWATCH_POS_X_COMPONENT) != null &&
                (
                        (level.dimension() == Level.END && player.getItemInHand(hand).get(ModComponents.STOPWATCH_POS_DIM_COMPONENT) == 3)||
                                (level.dimension() == Level.NETHER && player.getItemInHand(hand).get(ModComponents.STOPWATCH_POS_DIM_COMPONENT) == 2)||
                                (level.dimension() == Level.OVERWORLD && player.getItemInHand(hand).get(ModComponents.STOPWATCH_POS_DIM_COMPONENT) == 1)
                        )) {
            int x;
            int y;
            int z;
            x = player.getItemInHand(hand).get(ModComponents.STOPWATCH_POS_X_COMPONENT);
            y = player.getItemInHand(hand).get(ModComponents.STOPWATCH_POS_Y_COMPONENT);
            z = player.getItemInHand(hand).get(ModComponents.STOPWATCH_POS_Z_COMPONENT);
            player.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
            level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
            for (int i = 0; i < 18; i++) {
                level.addParticle(ParticleTypes.PORTAL,
                        player.getX()+Math.random(),
                        player.getY()+Math.random(),
                        player.getZ()+Math.random(),

                        Math.random() - 0.5,
                        Math.random() - 0.5,
                        Math.random() - 0.5);

                level.addParticle(ParticleTypes.PORTAL,
                        x+Math.random(),
                        y+Math.random(),
                        z+Math.random(),

                        Math.random() - 0.5,
                        Math.random() - 0.5,
                        Math.random() - 0.5);
            }
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
            player.resetFallDistance();
            double cos = Math.abs(player.getX());
            double sin = Math.abs(player.getZ());
            player.teleportTo(x, y, z);
            player.addEffect(new MobEffectInstance(ModEffects.SHIFTED, 30,0));
            if(level instanceof ServerLevel serverLevel) {

                double cos2 = Math.abs(player.getItemInHand(hand).get(ModComponents.STOPWATCH_POS_X_COMPONENT));
                double cos3 = Math.abs(cos-cos2);
                ;
                double sin2 = Math.abs(player.getItemInHand(hand).get(ModComponents.STOPWATCH_POS_Z_COMPONENT));
                double sin3 = Math.abs(sin-sin2);


                int dmg = 19;
                double divergence = cos3;
                if(sin3>cos3)
                {
                    divergence = sin3;
                }

                if(divergence<=safety)
                {
                    dmg=0;
                }
                else
                {
                    divergence/=10;

                    if(divergence>=19)
                    {
                        divergence=19;
                    }
                    else
                    {
                        dmg=(int)divergence;
                    }
                }



                player.hurtServer(serverLevel, ModDamageTypes.create(level, ModDamageTypes.FRAY), dmg);

            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;

    }
}
