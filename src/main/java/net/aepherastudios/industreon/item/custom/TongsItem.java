package net.aepherastudios.industreon.item.custom;

import net.minecraft.world.item.Item;

public class TongsItem extends Item {

    public TongsItem(Properties properties) {
        super(properties);
    }

    public enum TongsState {
        BILLET,
        CRUCIBLE,
        HOT_TOOL_PART,
        TOOL_PART,
    }
}
