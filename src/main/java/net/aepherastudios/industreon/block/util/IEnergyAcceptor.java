package net.aepherastudios.industreon.block.util;

public interface IEnergyAcceptor {
    int ratedVoltage();
    int maximumVoltage();
    int requiredCurrent();
}
