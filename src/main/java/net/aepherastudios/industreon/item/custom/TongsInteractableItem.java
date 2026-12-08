package net.aepherastudios.industreon.item.custom;

import net.aepherastudios.industreon.util.VecTr;
import net.minecraft.world.item.Item;
import org.joml.Vector3f;

public class TongsInteractableItem extends Item {

    private final TongsItem.TongsState tongsState;
    private final Vector3f position;
    private final Vector3f rotation;
    private final Vector3f scale;

    public TongsInteractableItem(Properties properties, TongsItem.TongsState tongsState, Vector3f position, Vector3f rotation, Vector3f scale) {
        super(properties);
        this.tongsState = tongsState;
        this.position = new Vector3f(position);
        this.rotation = new Vector3f(rotation);
        this.scale = new Vector3f(scale);
    }

    public TongsInteractableItem(Properties properties, TongsItem.TongsState tongsState) {
        super(properties);
        this.tongsState = tongsState;
        this.position = new Vector3f();
        this.rotation = new Vector3f();
        this.scale = new Vector3f();
    }

    public TongsInteractableItem(Properties properties, TongsItem.TongsState tongsState, VecTr vecTr) {
        super(properties);
        this.tongsState = tongsState;
        this.position = new Vector3f(vecTr.getPosition());
        this.rotation = new Vector3f(vecTr.getRotation());
        this.scale = new Vector3f(vecTr.getScale());
    }

    public TongsItem.TongsState getTongsState() {
        return tongsState;
    }

    public Vector3f getPosition() {
        return position;
    }

    public Vector3f getRotation() {
        return rotation;
    }

    public Vector3f getScale() {
        return scale;
    }
}
