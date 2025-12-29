package com.nfsystems.core.ports;

public interface VendingActuatorPort {
    boolean vend(char row, int column);
}
