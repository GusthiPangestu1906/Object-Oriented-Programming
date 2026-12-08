package com.vortexpc.configurator;

import com.vortexpc.component.Component; 
import com.vortexpc.component.core.CPU; 
import com.vortexpc.component.core.Motherboard;
import com.vortexpc.component.core.RAM;

import java.util.ArrayList;
import java.util.List;

public class PC {
    private CPU cpu;
    private Motherboard motherboard;
    private List<RAM> ramSticks = new ArrayList<>(); 
    
    private final List<Component> installedComponents = new ArrayList<>(); 

    public PC() { 

    }

    public void setCPU(CPU cpu) { 
	this.cpu = cpu; 
    }

    public void setMotherboard(Motherboard motherboard) { 
	this.motherboard = motherboard; 
    }

    public void addRamStick(RAM ram) { 
	this.ramSticks.add(ram); 
    }

    public void addComponent(Component c) { 
	this.installedComponents.add(c); 
    }

    public CPU getCPU() { 
	return cpu; 
    }

    public Motherboard getMotherboard() { 
	return motherboard; 
    }

    public List<RAM> getRamSticks() { 
	return ramSticks; 
    }

    public double calculateTotalPrice() {
        double total = 0.0;
        
        if (cpu != null) {
            total += cpu.getPrice();
        }
        if (motherboard != null) {
            total += motherboard.getPrice();
        }
        
        for (RAM ram : ramSticks) {
            total += ram.getPrice();
        }
        
        for (Component c : installedComponents) {
            total += c.getPrice();
        }
        
        return total; 
    }
    
    public void generateReport() { 
        System.out.println("--- PC Build Report ---");
        System.out.println("CPU: " + this.getCPU().getName()); 
        System.out.println("Motherboard: " + this.getMotherboard().getName());
        System.out.println("RAM Sticks: " + this.ramSticks.size()); 
        System.out.println("-----------------------");
    }
}