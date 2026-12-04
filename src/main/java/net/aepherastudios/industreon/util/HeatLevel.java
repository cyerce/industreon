package net.aepherastudios.industreon.util;

public enum HeatLevel {

    UNHEATED,
    LOW,
    MEDIUM,
    HIGH;

    public boolean isAtLeast(HeatLevel heatLevel) {
        return heatLevel != null && this.ordinal() >= heatLevel.ordinal();
    }
}