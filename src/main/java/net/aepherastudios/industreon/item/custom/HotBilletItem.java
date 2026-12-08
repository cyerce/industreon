package net.aepherastudios.industreon.item.custom;

import net.aepherastudios.industreon.util.HotItem;
import net.aepherastudios.industreon.util.VecTr;
import org.joml.Vector3f;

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
}
