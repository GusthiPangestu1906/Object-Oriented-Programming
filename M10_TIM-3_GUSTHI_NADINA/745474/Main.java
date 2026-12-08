import com.vortexpc.configurator.PC;
import com.vortexpc.component.Component; 
import com.vortexpc.component.core.CPU; 
import com.vortexpc.component.core.Motherboard;
import com.vortexpc.component.core.RAM;
import com.pcbuilder.reporting.PCReportGenerator; 

import java.text.NumberFormat;
import java.util.Locale;

class SSD implements Component { 
    private final String capacity = "Samsung 1TB NVMe";
    private final double price = 1500000.0;
    public String getName() { return "SSD: " + capacity; }
    public double getPrice() { return price; }
}

class Mouse implements Component { 
    private final String model = "Logitech G Pro";
    private final double price = 1100000.0;
    public String getName() { return "Mouse: " + model; }
    public double getPrice() { return price; }
}


public class Main {
    public static void main(String[] args) {
        PC dreamRig = new PC();

        NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        
        System.out.println("--- APLIKASI KONFIGURATOR PC (v1.0) ---");
        System.out.println("Memulai konfigurasi PC baru: 'The Architect's Dream'");
        System.out.println("--------------------------------------------------");

        CPU cpu = new CPU("Intel Core i9-14900K", 8500000.0);
        Motherboard mobo = new Motherboard("ASUS ROG Z790 HERO", 7000000.0);
        RAM ram1 = new RAM("32GB DDR5 (Stick 1)", 1800000.0);
        RAM ram2 = new RAM("32GB DDR5 (Stick 2)", 1800000.0);
        
        Component ssd = new SSD(); 
        Component mouse = new Mouse(); 
        
        dreamRig.setCPU(cpu);
        dreamRig.setMotherboard(mobo);
        dreamRig.addRamStick(ram1);
        dreamRig.addRamStick(ram2);
        
        dreamRig.addComponent(ssd); 
        dreamRig.addComponent(mouse); 
        
        PCReportGenerator reporter = new PCReportGenerator();
        System.out.println("\n Melaporkan Detail Komponen (Misi 2 Refactoring Test):");
        reporter.generateReport(dreamRig); 
        
        double finalPrice = dreamRig.calculateTotalPrice();

        System.out.println("==================================================");
        System.out.println("                  FINAL SUMMARY                   ");
        System.out.println("==================================================");
        System.out.println("Total Harga Komponen Inti: " + rupiahFormat.format(finalPrice));
        System.out.println("--------------------------------------------------");
        
        System.out.println("--- PC Build by Team [Ganti dengan Nama Tim Anda] ---");
        System.out.println("CPU: " + cpu.getName());
        System.out.println("Motherboard: " + mobo.getName());
        System.out.println("RAM: " + dreamRig.getRamSticks().size() + "x Stick (Total RAM: " + rupiahFormat.format(ram1.getPrice() * 2) + ")");
        System.out.println("Storage: " + ssd.getName() + " (" + rupiahFormat.format(ssd.getPrice()) + ")");
        System.out.println("Peripheral: " + mouse.getName() + " (" + rupiahFormat.format(mouse.getPrice()) + ")");
        System.out.println("---------------------------------");
        System.out.println("Final Price: " + rupiahFormat.format(finalPrice));
        System.out.println("--- Build Successful! ---");
    }
}