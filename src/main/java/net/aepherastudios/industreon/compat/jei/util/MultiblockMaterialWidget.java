package net.aepherastudios.industreon.compat.jei.util;

import mezz.jei.api.gui.ingredient.IRecipeSlotDrawable;
import mezz.jei.api.gui.inputs.RecipeSlotUnderMouse;
import mezz.jei.api.gui.widgets.ISlottedRecipeWidget;
import net.aepherastudios.industreon.compat.jei.category.MultiblockCategory;
import net.aepherastudios.industreon.multiblock.MultiblockMaterial;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenPosition;

import java.util.List;
import java.util.Optional;

public class MultiblockMaterialWidget implements ISlottedRecipeWidget {

    private static final int MATERIALS_PER_ROW = 6;
    private static final int MATERIAL_SLOT_X = 3;
    private static final int MATERIAL_SLOT_Y = 105;
    private static final int MATERIAL_SLOT_SPACING = 24;

    private int currentPage = 0;

    private final List<IRecipeSlotDrawable> slots;
    private final List<MultiblockMaterial> materials;

    public MultiblockMaterialWidget(List<IRecipeSlotDrawable> slots, List<MultiblockMaterial> materials) {
        this.slots = slots;
        this.materials = materials;

        for (int i = 0; i < slots.size(); i++) {
            int column = i % MATERIALS_PER_ROW;
            int row = i / MATERIALS_PER_ROW;

            int x = MATERIAL_SLOT_X + column * MATERIAL_SLOT_SPACING;
            int y = MATERIAL_SLOT_Y + row * MATERIAL_SLOT_SPACING;

            slots.get(i).setPosition(x, y);
        }
    }

    @Override
    public ScreenPosition getPosition() {
        return new ScreenPosition(0, 0);
    }

    @Override
    public void drawWidget(GuiGraphics graphics, double mouseX, double mouseY) {
        int startIndex = currentPage * MATERIALS_PER_ROW;
        int endIndex = Math.min(startIndex + MATERIALS_PER_ROW, slots.size());

        for (int i = startIndex; i < endIndex; i++) {
            IRecipeSlotDrawable slot = slots.get(i);

            int visibleIndex = i - startIndex;
            int column = visibleIndex % MATERIALS_PER_ROW;

            slot.setPosition(
                    MATERIAL_SLOT_X + column * MATERIAL_SLOT_SPACING,
                    MATERIAL_SLOT_Y
            );

            slot.draw(graphics);

            if (slot.isMouseOver(mouseX, mouseY)) {
                slot.drawHoverOverlays(graphics);
            }
        }

        for (int i = startIndex; i < endIndex; i++) {
            MultiblockMaterial material = materials.get(i);

            int visibleIndex = i - startIndex;
            int column = visibleIndex % MATERIALS_PER_ROW;

            int x = MATERIAL_SLOT_X + column * MATERIAL_SLOT_SPACING - 4;
            int y = MATERIAL_SLOT_Y + 20;

            GUITextures.ICON_MEDIUM.render(graphics, x, y);

            graphics.drawCenteredString(
                    Minecraft.getInstance().font,
                    "x" + material.quantity(),
                    x + 12,
                    y + 2,
                    0xFFFFFF
            );
        }

        graphics.drawCenteredString(
                Minecraft.getInstance().font,
                String.valueOf(currentPage + 1),
                MultiblockCategory.CONTROL_X + 7,
                MultiblockCategory.MATERIALS_ICON_Y + 2,
                0xFFFFFF
        );
    }

    @Override
    public Optional<RecipeSlotUnderMouse> getSlotUnderMouse(double mouseX, double mouseY) {
        int startIndex = currentPage * MATERIALS_PER_ROW;
        int endIndex = Math.min(startIndex + MATERIALS_PER_ROW, slots.size());

        for (int i = startIndex; i < endIndex; i++) {
            IRecipeSlotDrawable slot = slots.get(i);

            if (slot.isMouseOver(mouseX, mouseY)) {
                return Optional.of(new RecipeSlotUnderMouse(slot, 0, 0));
            }
        }

        return Optional.empty();
    }

    public void nextPage() {
        int maxPage = (slots.size() - 1) / MATERIALS_PER_ROW;
        currentPage = Math.min(currentPage + 1, maxPage);
    }

    public void previousPage() {
        currentPage = Math.max(currentPage - 1, 0);
    }

    public int getCurrentPage() {
        return currentPage;
    }
}
