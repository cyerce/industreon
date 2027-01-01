package net.aepherastudios.industreon.block.custom;

import com.mojang.serialization.MapCodec;
import net.aepherastudios.industreon.block.entity.BasicCokingOvenBlockEntity;
import net.aepherastudios.industreon.block.entity.FluidPortBlockEntity;
import net.aepherastudios.industreon.block.util.FluidPipeNetworkManager;
import net.aepherastudios.industreon.block.util.IPipeConnectable;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class FluidPortBlock extends BaseCubeEntityBlock implements IPipeConnectable {

    private final MapCodec<FluidPortBlock> CODEC = simpleCodec(FluidPortBlock::new);
    public static final EnumProperty<FluidPortBlockEntity.FluidPortState> PORT_STATE = EnumProperty.create("port_state", FluidPortBlockEntity.FluidPortState.class);

    public FluidPortBlock(Properties properties){
        super(properties);
        registerDefaultState(this.stateDefinition.any().setValue(PORT_STATE, FluidPortBlockEntity.FluidPortState.NONE));
    }

    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState().setValue(PORT_STATE, FluidPortBlockEntity.FluidPortState.NONE);
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(new Property[]{PORT_STATE});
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

    @Override
    public ItemInteractionResult useItemOn(ItemStack pItemStack, BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (!pLevel.isClientSide()) {
            BlockEntity entity = pLevel.getBlockEntity(pPos);
            if(entity instanceof FluidPortBlockEntity fluidPortBlockEntity) {
                ((ServerPlayer) pPlayer).openMenu(new SimpleMenuProvider(fluidPortBlockEntity, Component.translatable("block.industreon.fluid_port")), pPos);
            } else {
                throw new IllegalStateException("Container Provider Missing for Fluid Port Block)");
            }
        }

        return ItemInteractionResult.sidedSuccess(pLevel.isClientSide());
    }
}
