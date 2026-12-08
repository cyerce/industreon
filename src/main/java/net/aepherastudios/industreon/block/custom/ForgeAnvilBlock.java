package net.aepherastudios.industreon.block.custom;

import com.mojang.serialization.MapCodec;
import net.aepherastudios.industreon.block.entity.ForgeAnvilBlockEntity;
import net.aepherastudios.industreon.util.HotItem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class ForgeAnvilBlock extends BaseRotatableCubeEntityBlock{

    private final MapCodec<ForgeAnvilBlock> CODEC = simpleCodec(ForgeAnvilBlock::new);

    public ForgeAnvilBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new ForgeAnvilBlockEntity(blockPos, blockState);
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack pItemStack, BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (!pLevel.isClientSide()) {
            BlockEntity entity = pLevel.getBlockEntity(pPos);
            if(entity instanceof ForgeAnvilBlockEntity forgeAnvilBlockEntity) {
                if ((forgeAnvilBlockEntity.getItemStackHandler().getStackInSlot(1).isEmpty())) {
                    ((ServerPlayer) pPlayer).openMenu(new SimpleMenuProvider(forgeAnvilBlockEntity, Component.translatable("block.industreon.forge_anvil")), pPos);
                } else if (!(forgeAnvilBlockEntity.getItemStackHandler().getStackInSlot(1).getItem() instanceof HotItem)) {
                    pLevel.addFreshEntity(new ItemEntity(pLevel, pPos.getX(), pPos.getY(), pPos.getZ(), forgeAnvilBlockEntity.getItemStackHandler().getStackInSlot(1)));
                } else {
                    ((ServerPlayer) pPlayer).openMenu(new SimpleMenuProvider(forgeAnvilBlockEntity, Component.translatable("block.industreon.forge_anvil")), pPos);
                }
            } else {
                throw new IllegalStateException("Container Provider Missing for Forge Anvil Block");
            }
        }

        return ItemInteractionResult.sidedSuccess(pLevel.isClientSide());
    }
}
