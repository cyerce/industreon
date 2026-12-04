package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class FluidPipeBlockEntity extends BlockEntity {

    public FluidPipeBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.PIPE_BE.get(), pos, blockState);
    }


}
