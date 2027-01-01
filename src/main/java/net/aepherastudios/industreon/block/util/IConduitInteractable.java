package net.aepherastudios.industreon.block.util;

import net.aepherastudios.industreon.block.entity.EnergyPortBlockEntity;

public interface IConduitInteractable {
    EnergyPortBlockEntity.EnergyPortState getEnergyPortState();
    Battery getBattery();
}
