package net.aepherastudios.industreon.event;

import net.aepherastudios.industreon.item.IndustreonItems;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

/**
  uhhhh i forgor 💀
 **/
public class HotItemRenderer {
    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        registerTint(event, 0xF5EBDD,
                IndustreonItems.SMALL_COPPER_BILLET.get(),
                IndustreonItems.MEDIUM_COPPER_BILLET.get(),
                IndustreonItems.LARGE_COPPER_BILLET.get(),
                IndustreonItems.SMALL_IRON_BILLET.get(),
                IndustreonItems.MEDIUM_IRON_BILLET.get(),
                IndustreonItems.LARGE_IRON_BILLET.get(),
                IndustreonItems.SMALL_GOLD_BILLET.get(),
                IndustreonItems.MEDIUM_GOLD_BILLET.get(),
                IndustreonItems.LARGE_GOLD_BILLET.get(),
                IndustreonItems.SMALL_BRONZE_BILLET.get(),
                IndustreonItems.MEDIUM_BRONZE_BILLET.get(),
                IndustreonItems.LARGE_BRONZE_BILLET.get(),
                IndustreonItems.SMALL_STEEL_BILLET.get(),
                IndustreonItems.MEDIUM_STEEL_BILLET.get(),
                IndustreonItems.LARGE_STEEL_BILLET.get(),
                IndustreonItems.IRON_BLOOM.get(),

                IndustreonItems.HEATED_COPPER_SWORD_BLADE.get(),
                IndustreonItems.HEATED_COPPER_SWORD_GUARD.get(),
                IndustreonItems.HEATED_COPPER_PICKAXE_HEAD.get(),
                IndustreonItems.HEATED_COPPER_AXE_HEAD.get(),
                IndustreonItems.HEATED_COPPER_SHOVEL_HEAD.get(),
                IndustreonItems.HEATED_COPPER_HOE_HEAD.get(),
                IndustreonItems.HEATED_COPPER_HAMMER_HEAD.get(),
                IndustreonItems.HEATED_IRON_SWORD_BLADE.get(),
                IndustreonItems.HEATED_IRON_SWORD_GUARD.get(),
                IndustreonItems.HEATED_IRON_PICKAXE_HEAD.get(),
                IndustreonItems.HEATED_IRON_AXE_HEAD.get(),
                IndustreonItems.HEATED_IRON_SHOVEL_HEAD.get(),
                IndustreonItems.HEATED_IRON_HOE_HEAD.get(),
                IndustreonItems.HEATED_IRON_HAMMER_HEAD.get(),
                IndustreonItems.HEATED_STEEL_SWORD_BLADE.get(),
                IndustreonItems.HEATED_STEEL_SWORD_GUARD.get(),
                IndustreonItems.HEATED_STEEL_PICKAXE_HEAD.get(),
                IndustreonItems.HEATED_STEEL_AXE_HEAD.get(),
                IndustreonItems.HEATED_STEEL_SHOVEL_HEAD.get(),
                IndustreonItems.HEATED_STEEL_HOE_HEAD.get(),
                IndustreonItems.HEATED_STEEL_HAMMER_HEAD.get(),
                IndustreonItems.HEATED_GOLDEN_SWORD_BLADE.get(),
                IndustreonItems.HEATED_GOLDEN_SWORD_GUARD.get(),
                IndustreonItems.HEATED_GOLDEN_PICKAXE_HEAD.get(),
                IndustreonItems.HEATED_GOLDEN_AXE_HEAD.get(),
                IndustreonItems.HEATED_GOLDEN_SHOVEL_HEAD.get(),
                IndustreonItems.HEATED_GOLDEN_HOE_HEAD.get(),
                IndustreonItems.HEATED_GOLDEN_HAMMER_HEAD.get(),
                IndustreonItems.HEATED_BRONZE_SWORD_BLADE.get(),
                IndustreonItems.HEATED_BRONZE_SWORD_GUARD.get(),
                IndustreonItems.HEATED_BRONZE_PICKAXE_HEAD.get(),
                IndustreonItems.HEATED_BRONZE_AXE_HEAD.get(),
                IndustreonItems.HEATED_BRONZE_SHOVEL_HEAD.get(),
                IndustreonItems.HEATED_BRONZE_HOE_HEAD.get(),
                IndustreonItems.HEATED_BRONZE_HAMMER_HEAD.get()
                );
    }

    private static void registerTint(RegisterColorHandlersEvent.Item event, int color, Item... items) {
        event.register((stack, tintIndex) -> {
            if (tintIndex != 0) return 0xFFFFFFFF;

            Minecraft minecraft = Minecraft.getInstance();

            if (minecraft.level == null) return color;

            long gameTime = minecraft.level.getGameTime();

            float t = (gameTime % 200) / 100.0F;
            if (t > 1.0F) {
                t = 2.0F - t;
            }

            return interpolateColor(0xFFA185, 0xFFFFFF, t);
        }, items);
    }

    private static int interpolateColor(int color1, int color2, float t) {
        int r1 = (color1 >> 16) & 0xFF;
        int g1 = (color1 >> 8) & 0xFF;
        int b1 = color1 & 0xFF;

        int r2 = (color2 >> 16) & 0xFF;
        int g2 = (color2 >> 8) & 0xFF;
        int b2 = color2 & 0xFF;

        int r = (int) Mth.lerp(t, r1, r2);
        int g = (int) Mth.lerp(t, g1, g2);
        int b = (int) Mth.lerp(t, b1, b2);

        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }
}
