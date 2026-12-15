package net.aepherastudios.industreon.item.custom;

import net.aepherastudios.industreon.util.HotItem;
import net.aepherastudios.industreon.util.VecTr;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.joml.Vector3f;

import java.util.List;
import java.util.Optional;

public class HotBilletItem extends TongsInteractableItem implements HotItem {
    public HotBilletItem(Properties properties, Vector3f position, Vector3f rotation, Vector3f scale) {
        super(properties, TongsItem.TongsState.BILLET, position, rotation, scale);
    }

    public HotBilletItem(Properties properties, VecTr vecTr) {
        super(properties, TongsItem.TongsState.BILLET, vecTr);
    }

    public HotBilletItem(Properties properties) {
        super(properties, TongsItem.TongsState.BILLET);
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
