package net.aepherastudios.industreon.block.custom;

import com.mojang.serialization.MapCodec;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.entity.LargeFluidTankControllerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class LargeFluidTankControllerBlock extends BaseRotatableCubeEntityBlock{

    private final MapCodec<LargeFluidTankControllerBlock> CODEC = simpleCodec(LargeFluidTankControllerBlock::new);

    public LargeFluidTankControllerBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new LargeFluidTankControllerBlockEntity(blockPos, blockState);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
        if(pLevel.isClientSide()) {
            return null;
        }

        return createTickerHelper(pBlockEntityType, IndustreonBlockEntities.LARGE_FLUID_TANK_CONTROLLER_BE.get(),
                (pLevel1, pPos, pState1, pBlockEntity) -> pBlockEntity.tick(pLevel1, pPos, pState1, pBlockEntity));
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack pItemStack, BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (!pLevel.isClientSide()) {
            BlockEntity entity = pLevel.getBlockEntity(pPos);
            Industreon.LOGGER.info("No block entity");
            if(entity instanceof LargeFluidTankControllerBlockEntity largeFluidTankControllerBlockEntity) {
                if (largeFluidTankControllerBlockEntity.isAssembled()) {
                    Industreon.LOGGER.info("Block entity found");
                    pPlayer.openMenu(new SimpleMenuProvider(largeFluidTankControllerBlockEntity, Component.translatable("multiblock.industreon.large_fluid_tank")), pPos);
                } else {
                    Industreon.LOGGER.info("Block entity found, not assembled");
                    pLevel.playSound(null, pPos, SoundEvents.NOTE_BLOCK_BASS.value(), SoundSource.BLOCKS, 1.0f, 1.0f);
                }
            } else {
                throw new IllegalStateException("Container Provider Missing for Large Fluid Tank Controller Block");
            }
        }

        return ItemInteractionResult.sidedSuccess(pLevel.isClientSide());
    }
}
