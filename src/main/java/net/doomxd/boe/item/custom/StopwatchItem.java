package net.doomxd.boe.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.portal.TeleportTransition;

public class StopwatchItem extends Item {
    BlockPos pos;
    DimensionType  dimensionType;
    boolean started=false;
    public StopwatchItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if(player.isShiftKeyDown()) {
            pos = player.blockPosition();
            dimensionType = level.dimensionType();
            started=true;
            return InteractionResult.SUCCESS;
        }
        if(started && dimensionType == level.dimensionType()) {
            player.teleportTo(pos.getX(), pos.getY(), pos.getZ());
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;

    }
}
