package net.aepherastudios.industreon.item.custom;

import net.aepherastudios.industreon.util.VecTr;
import org.joml.Vector3f;

public class ToolPartItem extends TongsInteractableItem {
    public ToolPartItem(Properties properties, Vector3f position, Vector3f rotation, Vector3f scale) {
        super(properties, TongsItem.TongsState.TOOL_PART, position, rotation, scale);
    }

    public ToolPartItem(Properties properties) {
        super(properties, TongsItem.TongsState.TOOL_PART);
    }

    public ToolPartItem(Properties properties, VecTr vecTr) {
        super(properties, TongsItem.TongsState.TOOL_PART, vecTr);
    }
}
