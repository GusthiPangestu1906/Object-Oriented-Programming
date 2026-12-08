// File: src/com/vortexpc/component/core/Motherboard.java
package com.vortexpc.component.core;

import com.vortexpc.component.Component;

public class Motherboard implements Component {
    private final String model;
    private final double price;

    public Motherboard(String model, double price) {
        this.model = model;
        this.price = price;
    }

    @Override
    public String getName() {
        return "Motherboard: " + model;
    }

    @Override
    public double getPrice() {
        return this.price; 
    }
}