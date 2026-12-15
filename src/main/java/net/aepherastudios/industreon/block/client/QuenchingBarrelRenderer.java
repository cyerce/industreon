package net.aepherastudios.industreon.block.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.aepherastudios.industreon.block.entity.QuenchingBarrelBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class QuenchingBarrelRenderer implements BlockEntityRenderer<QuenchingBarrelBlockEntity> {

    public QuenchingBarrelRenderer(BlockEntityRendererProvider.Context context) {
    }

    float minX = 2.0F / 16.0F;
    float maxX = 14.0F / 16.0F;

    float minY = 2.0F / 16.0F;
    float maxY = 14.0F / 16.0F;

    float minZ = 2.0F / 16.0F;
    float maxZ = 14.0F / 16.0F;

    @Override
    public void render(QuenchingBarrelBlockEntity quenchingBarrelBlockEntity, float v, PoseStack poseStack, MultiBufferSource multiBufferSource, int i, int i1) {
        FluidStack fluidStack = quenchingBarrelBlockEntity.getFluidTank().getFluid();
        if (fluidStack.isEmpty()) return;
        IClientFluidTypeExtensions extensions = IClientFluidTypeExtensions.of(fluidStack.getFluid());

        ResourceLocation stillTexture = extensions.getStillTexture(fluidStack);
        int tintColor = extensions.getTintColor(fluidStack);

        int a = (tintColor >> 24) & 0xFF;
        int r = (tintColor >> 16) & 0xFF;
        int g = (tintColor >> 8) & 0xFF;
        int b = tintColor & 0xFF;

        TextureAtlasSprite sprite = Minecraft.getInstance()
                .getTextureAtlas(InventoryMenu.BLOCK_ATLAS)
                .apply(stillTexture);

        float fill = (float) fluidStack.getAmount()
                / quenchingBarrelBlockEntity.getFluidTank().getCapacity();

        float fluidY = minY + (maxY - minY) * fill;

        RenderType renderType = RenderType.entityTranslucent(InventoryMenu.BLOCK_ATLAS);
        VertexConsumer consumer = multiBufferSource.getBuffer(renderType);



        PoseStack.Pose pose = poseStack.last();

        vertex(consumer, pose, minX, fluidY, minZ, sprite.getU0(), sprite.getV0(), r, g, b, a, 0, 1, 0, i, i1);
        vertex(consumer, pose, minX, fluidY, maxZ, sprite.getU0(), sprite.getV1(), r, g, b, a, 0, 1, 0, i, i1);
        vertex(consumer, pose, maxX, fluidY, maxZ, sprite.getU1(), sprite.getV1(), r, g, b, a, 0, 1, 0, i, i1);
        vertex(consumer, pose, maxX, fluidY, minZ, sprite.getU1(), sprite.getV0(), r, g, b, a, 0, 1, 0, i, i1);
    }

    private void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v, int r, int g, int b, int a, float nx, float ny, float nz, int packedLight, int packedOverlay) {
        consumer.addVertex(pose, x, y, z)
                .setColor(r, g, b, a)
                .setUv(u, v)
                .setUv1(
                        LightTexture.block(packedLight),
                        LightTexture.sky(packedLight)
                )
                .setUv2(
                        OverlayTexture.u(packedOverlay),
                        OverlayTexture.v(false)
                )
                .setNormal(pose, nx, ny, nz);
    }
}
