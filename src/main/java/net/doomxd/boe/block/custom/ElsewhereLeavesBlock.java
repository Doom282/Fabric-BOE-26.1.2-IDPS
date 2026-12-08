package net.doomxd.boe.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

public class ElsewhereLeavesBlock extends ElsewhereBlock{
    public static final BooleanProperty drop = BooleanProperty.create("drop");
    //THESE HAVE TO BE STATIC NUMB NUTS

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(drop);
    }



    public ElsewhereLeavesBlock(Properties properties, boolean dontdofalldmg) {
        super(properties, dontdofalldmg);
        registerDefaultState(defaultBlockState().setValue(drop, true));
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        level.setBlockAndUpdate(pos, state.setValue(drop, false));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if(state.getValue(drop)) {
            if(level.getRandom().nextInt(0,7) >=6)
            {
                dropResources(state, level, pos);
                player.level().playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.AZALEA_LEAVES_BREAK, SoundSource.PLAYERS, 1f, -100f);

            }
            level.setBlockAndUpdate(pos, state.setValue(drop, false));
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }

/**
    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);
    }
    **/
}
