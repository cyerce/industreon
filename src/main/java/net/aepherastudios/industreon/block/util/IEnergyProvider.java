package net.aepherastudios.industreon.block.util;

public interface IEnergyProvider {
    boolean providing();
    int outputVoltage();
    int outputCurrent();
    Battery getBattery();
}
