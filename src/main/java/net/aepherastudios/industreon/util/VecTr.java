package net.aepherastudios.industreon.util;

import org.joml.Vector3f;

public class VecTr {
    private final Vector3f position;
    private final Vector3f rotation;
    private final Vector3f scale;

    public VecTr(Vector3f position, Vector3f rotation, Vector3f scale) {
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
    }

    public VecTr() {
        this.position = new Vector3f();
        this.rotation = new Vector3f();
        this.scale = new Vector3f();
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

    public float getX() {
        return getPosition().x();
    }

    public float getY() {
        return getPosition().y();
    }

    public float getZ() {
        return getPosition().z();
    }

    public float getPitch() {
        return getRotation().x();
    }

    public float getYaw() {
        return getRotation().y();
    }

    public float getRoll() {
        return getRotation().z();
    }

    public float getSX() {
        return getScale().x();
    }

    public float getSY() {
        return getScale().y();
    }

    public float getSZ() {
        return getScale().z();
    }
}
