package net.aepherastudios.industreon.block.custom;

import com.mojang.serialization.MapCodec;
import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.entity.BurnerFurnaceBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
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

public class BurnerFurnaceBlock extends BaseRotatableLightableCubeEntityBlock{

    protected final MapCodec<BurnerFurnaceBlock> CODEC = simpleCodec(BurnerFurnaceBlock::new);

    public BurnerFurnaceBlock(Properties properties) {
        super(properties);
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack pItemStack, BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (!pLevel.isClientSide()) {
            BlockEntity entity = pLevel.getBlockEntity(pPos);
            if(entity instanceof BurnerFurnaceBlockEntity burnerFurnaceBlockEntity) {
                ((ServerPlayer) pPlayer).openMenu(new SimpleMenuProvider(burnerFurnaceBlockEntity, Component.translatable("block.industreon.burner_furnace")), pPos);
            } else {
                throw new IllegalStateException("WHO IN THE FLIPPEN WORLD TOOK OUR FRIGIN CONTAINER PROVIDER, LIKE WHO DOES THAT!!>=<> (also mentiy was here)");
            }
        }

        return ItemInteractionResult.sidedSuccess(pLevel.isClientSide());
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new BurnerFurnaceBlockEntity(blockPos, blockState);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide ? null : createTickerHelper(type, IndustreonBlockEntities.BURNER_FURNACE_BE.get(), BurnerFurnaceBlockEntity::serverTick);
    }

}
