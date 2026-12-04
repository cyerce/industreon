package net.aepherastudios.industreon.util;

import net.neoforged.neoforge.energy.EnergyStorage;

public interface IHaveBattery {
    EnergyStorage getBattery(int id);
}
