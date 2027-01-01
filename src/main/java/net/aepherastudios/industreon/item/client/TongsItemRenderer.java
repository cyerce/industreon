package net.aepherastudios.industreon.item.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.item.custom.TongsItem;
import net.aepherastudios.industreon.util.IHotItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class TongsItemRenderer extends BlockEntityWithoutLevelRenderer {

    private final ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();

    public TongsItemRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext transform, PoseStack poseStack,
                             MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        BakedModel model = Minecraft.getInstance()
                .getModelManager()
                .getModel(ModelResourceLocation.standalone(
                        ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "item/tongs_render")));

        for (BakedModel renderPass : model.getRenderPasses(stack, false)) {
            for (RenderType renderType : renderPass.getRenderTypes(stack, false)) {
                VertexConsumer buffer = bufferSource.getBuffer(renderType);
                itemRenderer.renderModelLists(renderPass, stack, packedLight, packedOverlay, poseStack, buffer);
            }
        }

        ItemStack heldItem = ((TongsItem) stack.getItem()).getHeldItem(stack);

        if (!heldItem.isEmpty()) {
            poseStack.pushPose();

            poseStack.mulPose(Axis.YP.rotationDegrees(90));
            poseStack.scale(0.5F, 0.5F, 1.5F);
            poseStack.translate(-0.15, 0, 0.335);

            itemRenderer.renderStatic(
                    heldItem,
                    ItemDisplayContext.FIXED,
                    heldItem.getItem() instanceof IHotItem
                            ? LightTexture.FULL_BRIGHT
                            : packedLight,
                    packedOverlay,
                    poseStack,
                    bufferSource,
                    Minecraft.getInstance().level,
                    0
            );

            poseStack.popPose();
        }
    }

}
