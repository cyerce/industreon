package net.aepherastudios.industreon.block.custom;

import com.mojang.serialization.MapCodec;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.entity.FluidPipeBlockEntity;
import net.aepherastudios.industreon.block.entity.FluidPortBlockEntity;
import net.aepherastudios.industreon.block.util.FluidPipeInteractable;
import net.aepherastudios.industreon.block.util.FluidPipeNetwork;
import net.aepherastudios.industreon.block.util.FluidPipeNetworkManager;
import net.aepherastudios.industreon.util.PipeConnectable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;

public class FluidPipeBlock extends BaseCubeEntityBlock implements PipeConnectable {

    public final VoxelShape SHAPE = Block.box(4,4,4,12, 12, 12);

    public static final BooleanProperty NORTH = BlockStateProperties.NORTH;
    public static final BooleanProperty EAST = BlockStateProperties.EAST;
    public static final BooleanProperty SOUTH = BlockStateProperties.SOUTH;
    public static final BooleanProperty WEST = BlockStateProperties.WEST;
    public static final BooleanProperty UP = BlockStateProperties.UP;
    public static final BooleanProperty DOWN = BlockStateProperties.DOWN;

    private MapCodec<FluidPipeBlock> CODEC = simpleCodec(FluidPipeBlock::new);
    
    public FluidPipeBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(((this.stateDefinition.any())
                .setValue(NORTH, false)
                .setValue(EAST, false)
                .setValue(SOUTH, false)
                .setValue(WEST, false)
                .setValue(UP, false)
                .setValue(DOWN, false)
        ));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new FluidPipeBlockEntity(blockPos, blockState);
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext){
        return SHAPE;
    }

    @Override
    public RenderShape getRenderShape(BlockState pState) {
        return RenderShape.MODEL;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(new Property[]{NORTH, SOUTH, EAST, WEST, UP, DOWN});
    }



    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        BlockPos pos = pContext.getClickedPos();
        Level level = pContext.getLevel();

        return this.defaultBlockState()
                .setValue(NORTH, level.getBlockState(pos.north()).getBlock() instanceof PipeConnectable)
                .setValue(EAST, level.getBlockState(pos.east()).getBlock() instanceof PipeConnectable)
                .setValue(SOUTH, level.getBlockState(pos.south()).getBlock() instanceof PipeConnectable)
                .setValue(WEST, level.getBlockState(pos.west()).getBlock() instanceof PipeConnectable)
                .setValue(UP, level.getBlockState(pos.above()).getBlock() instanceof PipeConnectable)
                .setValue(DOWN, level.getBlockState(pos.below()).getBlock() instanceof PipeConnectable);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return state
                .setValue(NORTH, level.getBlockState(pos.north()).getBlock() instanceof PipeConnectable)
                .setValue(EAST, level.getBlockState(pos.east()).getBlock() instanceof PipeConnectable)
                .setValue(SOUTH, level.getBlockState(pos.south()).getBlock() instanceof PipeConnectable)
                .setValue(WEST, level.getBlockState(pos.west()).getBlock() instanceof PipeConnectable)
                .setValue(UP, level.getBlockState(pos.above()).getBlock() instanceof PipeConnectable)
                .setValue(DOWN, level.getBlockState(pos.below()).getBlock() instanceof PipeConnectable);
    }

    public static boolean isConnected(LevelAccessor level, BlockPos pos, Direction direction) {
        BlockState state = level.getBlockState(pos);
        BlockState neighborState = level.getBlockState(pos.relative(direction));

        if (!(state.getBlock() instanceof FluidPipeBlock) || !(neighborState.getBlock() instanceof FluidPipeBlock)) {
            return false;
        }

        return state.getValue(getConnectionProperty(direction)) && neighborState.getValue(getConnectionProperty(direction.getOpposite()));
    }

    public static BooleanProperty getConnectionProperty(Direction direction) {
        return switch (direction) {
            case NORTH -> NORTH;
            case EAST -> EAST;
            case SOUTH -> SOUTH;
            case WEST -> WEST;
            case UP -> UP;
            case DOWN -> DOWN;
        };
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);

        if (level.isClientSide) return;
        if (oldState.getBlock() instanceof FluidPipeBlock) return;

        ServerLevel serverLevel = (ServerLevel) level;
        FluidPipeNetworkManager manager = FluidPipeNetworkManager.get(serverLevel);

        Set<FluidPipeNetwork> adjacentNetworks = new HashSet<>();

        for (Direction direction : Direction.values()) {
            BlockPos neighborPos = pos.relative(direction);
            BlockState neighborState = level.getBlockState(neighborPos);

            boolean connected = state.getValue(getConnectionProperty(direction));

            Industreon.LOGGER.info(
                    "Checking {} neighbor at {}: connected={}, block={}",
                    direction,
                    neighborPos,
                    connected,
                    neighborState.getBlock()
            );

            if (!connected) continue;
            if (!(neighborState.getBlock() instanceof FluidPipeBlock)) continue;

            FluidPipeNetwork network = manager.getNetworkAt(neighborPos);

            Industreon.LOGGER.info(
                    "Neighbor pipe at {} belongs to network {}",
                    neighborPos,
                    network == null ? "NULL" : network.getId()
            );

            if (network != null) {
                adjacentNetworks.add(network);
            }
        }

        FluidPipeNetwork network;

        if (adjacentNetworks.isEmpty()) {
            network = manager.createNetwork();
        } else {
            network = adjacentNetworks.iterator().next();
        }

        manager.addPipe(pos, network);

        for (FluidPipeNetwork adjacentNetwork : adjacentNetworks) {
            if (adjacentNetwork != network) {
                manager.mergeNetworks(network, adjacentNetwork);
            }
        }

        for (Direction direction : Direction.values()) {
            BlockPos neighborPos = pos.relative(direction);
            BlockEntity blockEntity = level.getBlockEntity(neighborPos);

            if (!(blockEntity instanceof FluidPipeInteractable interactable)) continue;
            if (interactable.getFluidPortState() == FluidPortBlockEntity.FluidPortState.NONE) continue;
            if (interactable.getFluidTank() == null) continue;

            manager.addEndpoint(neighborPos, network);
        }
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

        manager.splitNetwork(serverLevel, pos);
    }
}
