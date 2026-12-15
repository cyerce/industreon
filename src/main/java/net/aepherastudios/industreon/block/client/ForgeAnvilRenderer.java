package net.aepherastudios.industreon.block.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.custom.ForgeAnvilBlock;
import net.aepherastudios.industreon.block.entity.ForgeAnvilBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class ForgeAnvilRenderer implements BlockEntityRenderer<ForgeAnvilBlockEntity> {

    public ForgeAnvilRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(ForgeAnvilBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Direction facing = blockEntity.getBlockState().getValue(ForgeAnvilBlock.FACING);

        Vec3 inputPosition = rotatePosition(
                new Vec3(0.5, 1.0, 0.25),
                facing
        );

        Vec3 outputPosition = rotatePosition(
                new Vec3(0.5, 1.0, 0.75),
                facing
        );

        ItemStack inputStack = blockEntity.getItemStackHandler().getStackInSlot(
                blockEntity.INPUT_SLOT
        );

        ItemStack outputStack = blockEntity.getItemStackHandler().getStackInSlot(
                blockEntity.OUTPUT_SLOT
        );

        renderItem(inputStack, inputPosition, poseStack, bufferSource, packedLight, facing);
        renderItem(outputStack, outputPosition, poseStack, bufferSource, packedLight, facing);
    }

    private void renderItem(ItemStack stack, Vec3 position, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, Direction facing) {
        if (stack.isEmpty()) return;

        poseStack.pushPose();

        float yaw = facing.toYRot() - 90.0F;

        if (facing == Direction.EAST || facing == Direction.WEST) {
            yaw = facing.toYRot() + 90.0F;
        }


        poseStack.translate(position.x, position.y, position.z);
        poseStack.scale(0.33f, 0.33f, 0.33f);
        poseStack.mulPose(Axis.YP.rotationDegrees(yaw));
        poseStack.mulPose(Axis.XP.rotationDegrees(90));

        Minecraft.getInstance().getItemRenderer().renderStatic(
                stack,
                ItemDisplayContext.FIXED,
                packedLight,
                OverlayTexture.NO_OVERLAY,
                poseStack,
                bufferSource,
                null,
                0
        );

        poseStack.popPose();
    }

    private Vec3 rotatePosition(Vec3 position, Direction facing) {
        double x = position.x - 0.5;
        double z = position.z - 0.5;

        return switch (facing) {
            case NORTH -> position;
            case SOUTH -> new Vec3(0.5 - x, position.y, 0.5 - z);
            case EAST -> new Vec3(0.5 - z, position.y, 0.5 + x);
            case WEST -> new Vec3(0.5 + z, position.y, 0.5 - x);
            default -> position;
        };
    }
}
