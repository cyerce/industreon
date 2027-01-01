package net.aepherastudios.industreon.block.custom;

import com.mojang.serialization.MapCodec;
import net.aepherastudios.industreon.block.entity.QuenchingBarrelBlockEntity;
import net.aepherastudios.industreon.item.custom.TongsInteractableItem;
import net.aepherastudios.industreon.item.custom.TongsItem;
import net.aepherastudios.industreon.block.util.IPipeConnectable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.fluids.FluidUtil;
import org.jetbrains.annotations.Nullable;

public class QuenchingBarrelBlock extends BaseCubeEntityBlock implements IPipeConnectable {

    private final MapCodec<QuenchingBarrelBlock> CODEC = simpleCodec(QuenchingBarrelBlock::new);

    VoxelShape SHAPE = Shapes.or(
            Block.box(0, 0, 0, 16, 2, 16),
            Block.box(0, 2, 0, 2, 16, 16),
            Block.box(14, 2, 0, 16, 16, 16),
            Block.box(2, 2, 14, 14, 16, 16),
            Block.box(2, 2, 0, 14, 16, 2)
    );

    public QuenchingBarrelBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new QuenchingBarrelBlockEntity(blockPos, blockState);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {

        if (stack.getItem() instanceof TongsItem) {
            if (TongsItem.isHoldingItem(stack)) {
                if (TongsItem.getHeldItem(stack).getItem() instanceof TongsInteractableItem tongsInteractableItem) {
                    TongsItem.TongsState tongsState = tongsInteractableItem.getTongsState();
                    if (tongsState == TongsItem.TongsState.HOT_TOOL_PART) {
                        BlockEntity blockEntity = level.getBlockEntity(pos);
                        if (blockEntity instanceof QuenchingBarrelBlockEntity quenchingBarrelBlockEntity) {
                            return quenchingBarrelBlockEntity.process(stack);
                        }
                    }
                }
            }
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (FluidUtil.interactWithFluidHandler(
                player, hand, level, pos, hitResult.getDirection())) {
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getOcclusionShape(BlockState state, BlockGetter level, BlockPos pos) {
        return SHAPE;
    }
}
