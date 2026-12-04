package net.aepherastudios.industreon.multiblock;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.RenderStateShard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MultiblockProjection {

    private MultiblockProjection() {}

    public static MultiblockProjectionResult project(MultiblockDefinition definition, int width, int height, int visibleLayers) {
        float projectedWidth = (float) ((definition.size.getX() + definition.size.getZ()) / Math.sqrt(2.0));
        float projectedHeight = (float) ((definition.size.getX() + definition.size.getZ()) / Math.sqrt(6.0) + definition.size.getY() * Math.sqrt(2.0 / 3.0));
        float scale = Math.min(width / projectedWidth, height / projectedHeight);
        float offsetX = (width + projectedWidth * scale) / 2.0F;
        float offsetY = (height - projectedHeight * scale) / 2.0F + scale * (definition.size.getZ() / (float) Math.sqrt(6.0) + definition.size.getY() * (float) Math.sqrt(2.0 / 3.0));

        List<MultiblockRenderBlock> visibleBlocks = new ArrayList<>();

        for (MultiblockRenderBlock block : definition.getRenderBlocks()) {
            if (block.y() >= visibleLayers) continue;

            visibleBlocks.add(block);
        }

        return new MultiblockProjectionResult(visibleBlocks, scale, offsetX, offsetY);
    }

    public static void applyIsometricTransform(PoseStack poseStack, float scale) {
        poseStack.scale(scale, -scale, scale);
        poseStack.mulPose(Axis.XP.rotationDegrees(35.264F));
        poseStack.mulPose(Axis.YP.rotationDegrees(225.0F));
    }
}
