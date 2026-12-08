// File: src/com/vortexpc/component/core/RAM.java
package com.vortexpc.component.core;

import com.vortexpc.component.Component;

public class RAM implements Component {
    private final String capacity;
    private final double price;

    public RAM(String capacity, double price) {
        this.capacity = capacity;
        this.price = price;
    }

    @Override
    public String getName() {
        return "RAM: " + capacity;
    }

    @Override
    public double getPrice() {
        return this.price; 
    }
}