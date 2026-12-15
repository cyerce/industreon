package net.aepherastudios.industreon.item.custom;

import net.aepherastudios.industreon.data.IndustreonDataComponents;
import net.aepherastudios.industreon.util.VecTr;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrindstoneBlock;
import org.joml.Vector3f;

import java.util.function.Supplier;

public class UnsharpenedToolPartItem extends TongsInteractableItem {

    private final Supplier<? extends Item> replacementItem;

    public UnsharpenedToolPartItem(Properties properties, Vector3f position, Vector3f rotation, Vector3f scale, Supplier<? extends Item> replacementItem) {
        super(properties, TongsItem.TongsState.TOOL_PART, position, rotation, scale);
        this.replacementItem = replacementItem;
    }

    public UnsharpenedToolPartItem(Properties properties, VecTr vecTr, Supplier<? extends Item> replacementItem) {
        super(properties, TongsItem.TongsState.TOOL_PART, vecTr);
        this.replacementItem = replacementItem;
    }

    public UnsharpenedToolPartItem(Properties properties, Supplier<? extends Item> replacementItem) {
        super(properties, TongsItem.TongsState.TOOL_PART, new VecTr());
        this.replacementItem = replacementItem;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();

        if (!level.getBlockState(context.getClickedPos()).is(Blocks.GRINDSTONE)) {
            return InteractionResult.PASS;
        }

        if (player == null) return InteractionResult.PASS;

        ItemStack stack = context.getItemInHand();

        stack.set(IndustreonDataComponents.SHARPENING_POS.get(), context.getClickedPos());
        player.startUsingItem(context.getHand());

        return InteractionResult.CONSUME;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 1000;
    }

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack stack, int remainingUseDuration) {
        if (!(livingEntity instanceof Player player)) return;

        BlockPos pos = stack.get(IndustreonDataComponents.SHARPENING_POS.get());

        if (pos == null || !level.getBlockState(pos).is(Blocks.GRINDSTONE)) {
            player.stopUsingItem();
            return;
        }

        if (level.isClientSide()) return;

        int maxProgress = stack.getOrDefault(
                IndustreonDataComponents.MAX_SHARPENING.get(), 0
        );

        int progress = stack.getOrDefault(
                IndustreonDataComponents.SHARPENING_PROGRESS.get(), 0
        ) + 1;

        stack.set(IndustreonDataComponents.SHARPENING_PROGRESS.get(), progress);

        Direction facing = level.getBlockState(pos).getValue(GrindstoneBlock.FACING).getOpposite();

        double x = pos.getX() + 0.5 + facing.getStepX() * 0.5;
        double y = pos.getY() + 0.5;
        double z = pos.getZ() + 0.5 + facing.getStepZ() * 0.5;

        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    ParticleTypes.CRIT,
                    x, y, z,
                    1,
                    0.05, 0.05, 0.05,
                    0.15
            );

            serverLevel.playSound(null, pos, SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS, 1, 1);
        }

        if (progress > maxProgress) {
            ItemStack result = finishUsingItem(stack, level, player);

            player.setItemInHand(player.getUsedItemHand(), result);
            player.stopUsingItem();
        }
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int timeCharged) {
        stack.remove(IndustreonDataComponents.SHARPENING_POS.get());
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        stack.remove(IndustreonDataComponents.SHARPENING_POS.get());

        if (level.isClientSide()) return stack;

        ItemStack result = new ItemStack(replacementItem.get());

        return result;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        int progress = stack.getOrDefault(IndustreonDataComponents.SHARPENING_PROGRESS.get(), 0);
        int max = stack.getOrDefault(IndustreonDataComponents.MAX_SHARPENING.get(), 100);

        return Math.round(13.0F * progress / max);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        int progress = stack.getOrDefault(
                IndustreonDataComponents.SHARPENING_PROGRESS.get(), 0);
        int max = stack.getOrDefault(
                IndustreonDataComponents.MAX_SHARPENING.get(), 100);

        float ratio = Math.clamp((float) progress / max, 0.0F, 1.0F);

        int red = Math.round(255 * (1.0F - ratio));
        int green = Math.round(255 * ratio);

        return (red << 16) | (green << 8);
    }
}
