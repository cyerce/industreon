package net.aepherastudios.industreon.item.custom;

import net.aepherastudios.industreon.util.IHotItem;
import net.aepherastudios.industreon.util.VecTr;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.joml.Vector3f;

import java.util.List;

public class HotToolPartItem extends TongsInteractableItem implements IHotItem {
    public HotToolPartItem(Properties properties, Vector3f position, Vector3f rotation, Vector3f scale) {
        super(properties, TongsItem.TongsState.HOT_TOOL_PART, position, rotation, scale);
    }

    public HotToolPartItem(Properties properties, VecTr vecTr) {
        super(properties, TongsItem.TongsState.HOT_TOOL_PART, vecTr);
    }

    public HotToolPartItem(Properties properties) {
        super(properties, TongsItem.TongsState.HOT_TOOL_PART);
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return 1;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.industreon.hot"));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.industreon.hold_shift"));

        }
    }
}
