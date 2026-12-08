package net.aepherastudios.industreon.item.custom;

import net.aepherastudios.industreon.util.HotItem;
import net.aepherastudios.industreon.util.VecTr;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;

public class HotToolPartItem extends TongsInteractableItem implements HotItem {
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
}
