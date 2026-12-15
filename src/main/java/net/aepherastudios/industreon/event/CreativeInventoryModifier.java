package net.aepherastudios.industreon.event;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.item.IndustreonCreativeModeTabs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import org.lwjgl.glfw.GLFW;

import javax.annotation.Nullable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

/**
 What the fuck did you just fucking say about me, you little bitch?
 I’ll have you know I graduated top of my class in the Navy Seals, and I’ve been involved in numerous secret raids on Al-Quaeda,
 and I have over 300 confirmed kills. I am trained in guerilla warfare and I’m the top sniper in the entire US armed forces.
 You are nothing to me but just another target.
 I will wipe you the fuck out with precision the likes of which has never been seen before on this Earth, mark my fucking words.
 You think you can get away with saying that shit to me over the Internet? Think again, fucker.
 As we speak I am contacting my secret network of spies across the USA and your IP is being traced right now so you better prepare for the storm, maggot.
 The storm that wipes out the pathetic little thing you call your life. You’re fucking dead, kid.
 I can be anywhere, anytime, and I can kill you in over seven hundred ways, and that’s just with my bare hands.
 Not only am I extensively trained in unarmed combat, but I have access to the entire arsenal of the United States Marine Corps
 and I will use it to its full extent to wipe your miserable ass off the face of the continent, you little shit.
 If only you could have known what unholy retribution your little “clever” comment was about to bring down upon you,
 maybe you would have held your fucking tongue. But you couldn’t, you didn’t, and now you’re paying the price, you goddamn idiot.
 I will shit fury all over you and you will drown in it. You’re fucking dead, kiddo
 **/
@EventBusSubscriber(modid = Industreon.MOD_ID, value = Dist.CLIENT)
public class CreativeInventoryModifier {

    private static final List<Component> CATEGORY_NAMES = List.of(
            Component.translatable("creativetab.industreon.machinery"),
            Component.translatable("creativetab.industreon.building_blocks"),
            Component.translatable("creativetab.industreon.smithing"),
            Component.translatable("creativetab.industreon.resources"),
            Component.translatable("creativetab.industreon.equipment")
    );

    private static final ResourceLocation TAB_UNSELECTED = ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/icon/tab_left_unselected.png");
    private static final ResourceLocation TAB_SELECTED_TOP = ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/icon/tab_left_selected_1.png");
    private static final ResourceLocation TAB_SELECTED_MIDDLE = ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/icon/tab_left_selected_2.png");
    private static final ResourceLocation TAB_SELECTED_BOTTOM = ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/icon/tab_left_selected_3.png");

    private static final int CATEGORY_COUNT = 5;
    private static int selectedTab = 0;
    private static int selectedCategory;
    private static boolean industreonTabActive = false;
    private static CreativeModeInventoryScreen lastCreativeScreen = null;

    private static Field SELECTED_TAB_FIELD;

    @SubscribeEvent
    public static void onScreenRender(ScreenEvent.Render.Post event) {
        if (!(event.getScreen() instanceof CreativeModeInventoryScreen)) return;

        CreativeModeInventoryScreen screen = (CreativeModeInventoryScreen) event.getScreen();

        boolean isIndustreonTab = getSelectedTab() == IndustreonCreativeModeTabs.INDUSTREON.get();

        boolean newScreen = screen != lastCreativeScreen;

        if (newScreen) {
            lastCreativeScreen = screen;
            industreonTabActive = false;
        }

        if (isIndustreonTab && !industreonTabActive) {
            refreshCategory(screen);
        }

        industreonTabActive = isIndustreonTab;

        renderCategoryTooltips(event, screen);

        if (!isIndustreonTab) return;

        int tabX = screen.getGuiLeft() - 28;
        int tabY = screen.getGuiTop();

        for (int i = 0; i < CATEGORY_COUNT; i++) {
            int currentTabY = tabY + (i * 26);

            ResourceLocation texture = TAB_UNSELECTED;

            if (i == selectedCategory) {
                if (i == 0) {
                    texture = TAB_SELECTED_TOP;
                } else if (i == CATEGORY_COUNT - 1) {
                    texture = TAB_SELECTED_BOTTOM;
                } else {
                    texture = TAB_SELECTED_MIDDLE;
                }
            }

            event.getGuiGraphics().blit(
                    texture,
                    tabX,
                    currentTabY,
                    0, 0,
                    32, 26,
                    32, 26
            );

            int iconX = tabX + 8;
            int iconY = currentTabY + 5;

            event.getGuiGraphics().renderItem(
                    new ItemStack(IndustreonCreativeModeTabs.TAB_ICONS.get(i).get()),
                    iconX,
                    iconY
            );

            int labelX = screen.getGuiLeft() + 8;
            int labelY = screen.getGuiTop() + 6;

            event.getGuiGraphics().drawString(
                    Minecraft.getInstance().font,
                    CATEGORY_NAMES.get(selectedCategory),
                    labelX,
                    labelY,
                    0x404040,
                    false
            );

        }
    }

    @SubscribeEvent
    public static void onMouseClick(ScreenEvent.MouseButtonPressed.Pre event) {
        if (!(event.getScreen() instanceof CreativeModeInventoryScreen screen)) {
            return;
        }

        if (event.getButton() != GLFW.GLFW_MOUSE_BUTTON_1) {
            return;
        }

        double mouseX = event.getMouseX();
        double mouseY = event.getMouseY();

        CreativeModeTab industreonTab = IndustreonCreativeModeTabs.INDUSTREON.get();

        try {
            int vanillaTabX = screen.getGuiLeft() + (int) GET_TAB_X.invoke(screen, industreonTab);
            int vanillaTabY = screen.getGuiTop() + (int) GET_TAB_Y.invoke(screen, industreonTab);

            if (getSelectedTab() == industreonTab
                    && mouseX >= vanillaTabX && mouseX < vanillaTabX + 26
                    && mouseY >= vanillaTabY && mouseY < vanillaTabY + 32) {

                refreshCategory(screen);
                event.setCanceled(true);
                return;
            }

        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException("Failed to retrieve Industreon tab position", e);
        }

        if (getSelectedTab() != industreonTab) {
            return;
        }

        int tabX = screen.getGuiLeft() - 28;
        int tabY = screen.getGuiTop();

        for (int i = 0; i < CATEGORY_COUNT; i++) {
            int currentCategoryY = tabY + (i * 26);

            if (mouseX >= tabX && mouseX < tabX + 32
                    && mouseY >= currentCategoryY && mouseY < currentCategoryY + 26) {

                selectedCategory = i;
                refreshCategory(screen);
                event.setCanceled(true);
                return;
            }
        }
    }

    @SubscribeEvent
    public static void onPostInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof CreativeModeInventoryScreen screen) || !industreonTabActive) {
            return;
        }

        refreshCategory(screen);
    }

    private static void renderCategoryTooltips(ScreenEvent.Render.Post event, CreativeModeInventoryScreen screen) {
        GuiGraphics graphics = event.getGuiGraphics();
        int mouseX = event.getMouseX();
        int mouseY = event.getMouseY();

        int tabX = screen.getGuiLeft() - 28;
        int tabY = screen.getGuiTop();

        if (getSelectedTab() == IndustreonCreativeModeTabs.INDUSTREON.get()) {
            for (int i = 0; i < CATEGORY_COUNT; i++) {
                int currentTabY = tabY + (i * 26);

                if (mouseX >= tabX && mouseX < tabX + 32
                        && mouseY >= currentTabY && mouseY < currentTabY + 26) {

                    graphics.renderTooltip(
                            Minecraft.getInstance().font,
                            CATEGORY_NAMES.get(i),
                            mouseX,
                            mouseY
                    );
                    return;
                }
            }
        }

        try {
            CreativeModeTab tab = IndustreonCreativeModeTabs.INDUSTREON.get();

            int vanillaTabX = screen.getGuiLeft() + (int) GET_TAB_X.invoke(screen, tab);
            int vanillaTabY = screen.getGuiTop() + (int) GET_TAB_Y.invoke(screen, tab);

            if (mouseX >= vanillaTabX && mouseX < vanillaTabX + 26
                    && mouseY >= vanillaTabY && mouseY < vanillaTabY + 32) {

                graphics.renderTooltip(
                        Minecraft.getInstance().font,
                        Component.translatable("creativetab.industreon.industreon"),
                        mouseX,
                        mouseY
                );
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException("Failed to retrieve creative tab position", e);
        }
    }

    static {
        try {
            SELECTED_TAB_FIELD = CreativeModeInventoryScreen.class.getDeclaredField("selectedTab");
            SELECTED_TAB_FIELD.setAccessible(true);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException("Failed to find CreativeModeInventoryScreen#selectedTab", e);
        }
    }

    @Nullable
    public static CreativeModeTab getSelectedTab() {
        try {
            return (CreativeModeTab) SELECTED_TAB_FIELD.get(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to read CreativeModeInventoryScreen#selectedTab", e);
        }
    }

    private static List<ItemStack> getCategoryItems(int category) {
        List<Supplier<? extends ItemLike>> items = switch (category) {
            case 0 -> IndustreonCreativeModeTabs.MACHINERY_ITEMS;
            case 1 -> IndustreonCreativeModeTabs.BUILDING_BLOCK_ITEMS;
            case 2 -> IndustreonCreativeModeTabs.FORGING_ITEMS;
            case 3 -> IndustreonCreativeModeTabs.RESOURCE_ITEMS;
            case 4 -> IndustreonCreativeModeTabs.EQUIPMENT_ITEMS;
            default -> IndustreonCreativeModeTabs.MACHINERY_ITEMS;
        };

        return items.stream()
                .map(item -> new ItemStack(item.get()))
                .toList();
    }

    private static final Method REFRESH_CONTENTS;
    private static final Method GET_TAB_X;
    private static final Method GET_TAB_Y;

    static {
        try {
            REFRESH_CONTENTS = CreativeModeInventoryScreen.class
                    .getDeclaredMethod("refreshCurrentTabContents", Collection.class);

            REFRESH_CONTENTS.setAccessible(true);

            GET_TAB_X = CreativeModeInventoryScreen.class
                    .getDeclaredMethod("getTabX", CreativeModeTab.class);

            GET_TAB_Y = CreativeModeInventoryScreen.class
                    .getDeclaredMethod("getTabY", CreativeModeTab.class);

            GET_TAB_X.setAccessible(true);
            GET_TAB_Y.setAccessible(true);

        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Could not find refreshCurrentTabContents", e);
        }
    }

    private static void refreshCategory(CreativeModeInventoryScreen screen) {
        try {
            REFRESH_CONTENTS.invoke(screen, getCategoryItems(selectedCategory));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException("Failed to refresh creative tab contents", e);
        }
    }
}