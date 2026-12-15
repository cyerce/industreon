package net.aepherastudios.industreon.multiblock;

import net.neoforged.neoforge.energy.EnergyStorage;

public interface IHaveBattery {
    EnergyStorage getBattery(int id);
}
