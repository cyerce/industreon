package net.aepherastudios.industreon.block.custom;

import com.mojang.serialization.MapCodec;
import net.aepherastudios.industreon.block.entity.FluidPortBlockEntity;
import net.aepherastudios.industreon.block.util.FluidPipeNetworkManager;
import net.aepherastudios.industreon.util.PipeConnectable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class FluidPortBlock extends BaseCubeEntityBlock implements PipeConnectable {

    private final MapCodec<FluidPortBlock> CODEC = simpleCodec(FluidPortBlock::new);

    public FluidPortBlock(Properties properties){
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new FluidPortBlockEntity(blockPos, blockState);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        super.onRemove(state, level, pos, newState, isMoving);

        if (state.getBlock() == newState.getBlock()) {
            return;
        }

        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        FluidPipeNetworkManager manager = FluidPipeNetworkManager.get(serverLevel);
        manager.removeEndpoint(pos);
    }
}
