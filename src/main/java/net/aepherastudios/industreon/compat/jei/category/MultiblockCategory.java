package net.aepherastudios.industreon.compat.jei.category;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotDrawablesView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.gui.inputs.IJeiInputHandler;
import mezz.jei.api.gui.inputs.IJeiUserInput;
import mezz.jei.api.gui.inputs.RecipeSlotUnderMouse;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.gui.widgets.IRecipeWidget;
import mezz.jei.api.gui.widgets.ISlottedRecipeWidget;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlocks;
import net.aepherastudios.industreon.compat.jei.util.GUITextures;
import net.aepherastudios.industreon.compat.jei.util.MultiblockMaterialWidget;
import net.aepherastudios.industreon.multiblock.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.joml.Matrix4f;

import java.util.*;

public class MultiblockCategory implements IRecipeCategory<MultiblockRecipe> {

    public static final int CONTROL_X = 151;
    public static final int LAYER_UP_Y = 20;
    public static final int LAYER_ICON_Y = 31;
    public static final int LAYER_DOWN_Y = 42;
    public static final int MATERIALS_UP_Y = 102;
    public static final int MATERIALS_ICON_Y = 113;
    public static final int MATERIALS_DOWN_Y = 124;

    private static final int VIEWER_X = 15;
    private static final int VIEWER_Y = 15;
    private static final int VIEWER_WIDTH = 105;
    private static final int VIEWER_HEIGHT = 85;

    private static final int MATERIALS_PER_ROW = 6;
    private static final int MATERIAL_SLOT_X = 3;
    private static final int MATERIAL_SLOT_Y = 105;
    private static final int MATERIAL_SLOT_SPACING = 24;

    private final Map<ResourceLocation, Integer> selectedLayers = new HashMap<>();
    private final Map<ResourceLocation, Integer> selectedMaterialGroups = new HashMap<>();

    public static final RecipeType<MultiblockRecipe> RECIPE_TYPE =
            RecipeType.create(Industreon.MOD_ID, "_multiblock", MultiblockRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;
    private final IGuiHelper guiHelper;

    public MultiblockCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(170, 140);
        this.icon = guiHelper.createDrawableIngredient(
                VanillaTypes.ITEM_STACK,
                new ItemStack(IndustreonBlocks.REFRACTORY_BRICKS.get())
        );
        this.guiHelper = guiHelper;
    }

    @Override
    public RecipeType<MultiblockRecipe> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.industreon.multiblock_construction");
    }

    @SuppressWarnings("removal")
    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    private int getSelectedLayer(MultiblockRecipe recipe) {
        return selectedLayers.getOrDefault(recipe.id(), 1);
    }

    private void setSelectedLayer(MultiblockRecipe recipe, int layer) {
        int maxLayer = recipe.definition().patterns.size();

        layer = Mth.clamp(layer, 1, maxLayer);

        selectedLayers.put(recipe.id(), layer);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, MultiblockRecipe recipe, IFocusGroup focuses) {
        for (int i = 0; i < recipe.materials().size(); i++) {
            MultiblockMaterial material = recipe.materials().get(i);

            int column = i % MATERIALS_PER_ROW;
            int row = i / MATERIALS_PER_ROW;

            int x = MATERIAL_SLOT_X + column * MATERIAL_SLOT_SPACING;
            int y = MATERIAL_SLOT_Y + row * MATERIAL_SLOT_SPACING;

            builder.addSlot(RecipeIngredientRole.INPUT, x, y)
                    .addItemStack(material.itemStack())
                    .setBackground(GUITextures.SLOT.getDrawable(guiHelper), -4, -4);
        }
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, MultiblockRecipe recipe, IFocusGroup focuses) {

        List<IRecipeSlotDrawable> slots = builder.getRecipeSlots()
                .getSlots(RecipeIngredientRole.INPUT);

        MultiblockMaterialWidget materialWidget =
                new MultiblockMaterialWidget(slots, recipe.materials());

        builder.addSlottedWidget(materialWidget, slots);

        builder.addInputHandler(new IJeiInputHandler() {

            @Override
            public ScreenRectangle getArea() {
                return new ScreenRectangle(CONTROL_X, LAYER_UP_Y, 15, 33);
            }

            @Override
            public boolean handleInput(double mouseX, double mouseY, IJeiUserInput input) {
                if (!input.getKey().equals(
                        InputConstants.Type.MOUSE.getOrCreate(InputConstants.MOUSE_BUTTON_LEFT))) {
                    return false;
                }

                if (mouseX < 0 || mouseX >= 15 ||
                        mouseY < 0 || mouseY >= 33) {
                    return false;
                }

                if (input.isSimulate()) {
                    return true;
                }

                if (mouseY < 11) {
                    int currentLayer = getSelectedLayer(recipe);
                    int nextLayer = Math.min(currentLayer + 1, recipe.definition().patterns.size());

                    if (nextLayer != currentLayer) {
                        setSelectedLayer(recipe, nextLayer);
                        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
                    }

                } else if (mouseY >= 22) {
                    int currentLayer = getSelectedLayer(recipe);
                    int nextLayer = Math.max(currentLayer - 1, 1);

                    if (nextLayer != currentLayer) {
                        setSelectedLayer(recipe, nextLayer);
                        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
                    }
                }

                return true;
            }

        });

        builder.addInputHandler(new IJeiInputHandler() {

            @Override
            public ScreenRectangle getArea() {
                return new ScreenRectangle(CONTROL_X, MATERIALS_UP_Y, 15, 33);
            }

            @Override
            public boolean handleInput(double mouseX, double mouseY, IJeiUserInput input) {
                if (!input.getKey().equals(
                        InputConstants.Type.MOUSE.getOrCreate(InputConstants.MOUSE_BUTTON_LEFT))) {
                    return false;
                }

                if (mouseX < 0 || mouseX >= 15 ||
                        mouseY < 0 || mouseY >= 33) {
                    return false;
                }

                if (input.isSimulate()) {
                    return true;
                }

                int currentPage = materialWidget.getCurrentPage();

                if (mouseY < 11) {
                    materialWidget.previousPage();
                } else if (mouseY >= 22) {
                    materialWidget.nextPage();
                }

                if (materialWidget.getCurrentPage() != currentPage) {
                    Minecraft.getInstance().getSoundManager().play(
                            SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
                }

                return true;
            }
        });
    }

    @Override
    public void draw(MultiblockRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();
        PoseStack poseStack = graphics.pose();
        MultiBufferSource.BufferSource bufferSource = graphics.bufferSource();
        GUITextures.UP.render(graphics, CONTROL_X, LAYER_UP_Y);
        GUITextures.ICON_SMALL.render(graphics, CONTROL_X, LAYER_ICON_Y);
        GUITextures.DOWN.render(graphics, CONTROL_X, LAYER_DOWN_Y);
        GUITextures.UP.render(graphics, CONTROL_X, MATERIALS_UP_Y);
        GUITextures.ICON_SMALL.render(graphics, CONTROL_X, MATERIALS_ICON_Y);
        GUITextures.DOWN.render(graphics, CONTROL_X, MATERIALS_DOWN_Y);
        MultiblockProjectionResult projection = MultiblockProjection.project(recipe.definition(), VIEWER_WIDTH, VIEWER_HEIGHT, getSelectedLayer(recipe));
        RenderType previewRenderType = MultiblockRenderTypes.multiblockPreview(TextureAtlas.LOCATION_BLOCKS);
        List<MultiblockRenderBlock> blocks = new ArrayList<>(projection.blocks());

        poseStack.pushPose();
        poseStack.translate(projection.offsetX(), projection.offsetY(), 100);
        MultiblockProjection.applyIsometricTransform(poseStack, projection.scale());
        Matrix4f matrix = poseStack.last().pose();

        for (MultiblockRenderBlock block : blocks) {
            poseStack.pushPose();
            poseStack.translate(block.x(), block.y(), block.z());
            poseStack.scale(1.0F, 1.0F, 1.0F);
            dispatcher.renderSingleBlock(block.state(), poseStack, bufferSource, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, previewRenderType);
            poseStack.popPose();
        }

        bufferSource.endBatch();
        poseStack.popPose();

        String layerText = String.valueOf(getSelectedLayer(recipe));
        graphics.drawCenteredString(Minecraft.getInstance().font, layerText, CONTROL_X + 7, LAYER_ICON_Y + 2, 0xFFFFFF);
    }
}

