// File: src/com/vortexpc/component/core/CPU.java
package com.vortexpc.component.core;

import com.vortexpc.component.Component;

public class CPU implements Component {
    private final String model;
    private final double price;

    public CPU(String model, double price) {
        this.model = model;
        this.price = price;
    }

    @Override
    public String getName() {
        return "CPU: " + model;
    }

    @Override
    public double getPrice() {
        return this.price; 
    }
}