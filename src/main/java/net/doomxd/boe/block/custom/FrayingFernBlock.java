package net.doomxd.boe.block.custom;

import net.doomxd.boe.effect.ModEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class FrayingFernBlock extends ElsewhereBlock{
    public FrayingFernBlock(Properties properties) {
        super(properties);
    }

    public void animateTick(final BlockState state, final Level level, final BlockPos pos, final RandomSource random) {
        if(Minecraft.getInstance().player.hasEffect(ModEffects.SHIFTED) || Minecraft.getInstance().player.hasEffect(ModEffects.OPENED_EYES))
        {
            if (random.nextInt(30) == 0 && (Boolean) level.environmentAttributes().getValue(EnvironmentAttributes.FIREFLY_BUSH_SOUNDS, pos) && level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos) <= pos.getY()) {
                level.playLocalSound(pos, SoundEvents.FIREFLY_BUSH_IDLE, SoundSource.AMBIENT, 1.0F, 1.0F, false);
            }

            if (random.nextDouble() <= 0.7) {
                double fireflyX = (double) pos.getX() + random.nextDouble() * (double) 10.0F - (double) 5.0F;
                double fireflyY = (double) pos.getY() + random.nextDouble() * (double) 5.0F;
                double fireflyZ = (double) pos.getZ() + random.nextDouble() * (double) 10.0F - (double) 5.0F;
                level.addParticle(ParticleTypes.FIREFLY, fireflyX, fireflyY, fireflyZ, (double) 0.0F, (double) 0.0F, (double) 0.0F);


                fireflyX = (double) pos.getX() + random.nextDouble() * (double) 10.0F - (double) 5.0F;
                fireflyY = (double) pos.getY() + random.nextDouble() * (double) 5.0F;
                fireflyZ = (double) pos.getZ() + random.nextDouble() * (double) 10.0F - (double) 5.0F;
                level.addParticle(ParticleTypes.FIREFLY, fireflyX, fireflyY, fireflyZ, (double) 0.0F, (double) 0.0F, (double) 0.0F);
            }
        }
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return Shapes.empty();
    }
    }
