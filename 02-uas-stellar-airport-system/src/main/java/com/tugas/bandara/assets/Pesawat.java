package com.tugas.bandara.assets;

public abstract class Pesawat {

    protected String kodePesawat;
    protected int kapasitasKursi;
    protected String status;
    protected String kodeMaskapai; // <-- Atribut Baru

    // Constructor Diupdate
    public Pesawat(String kodePesawat, int kapasitasKursi, String status, String kodeMaskapai) {
        this.kodePesawat = kodePesawat;
        this.kapasitasKursi = kapasitasKursi;
        this.status = status;
        this.kodeMaskapai = kodeMaskapai;
    }

    public String getKodePesawat() { return this.kodePesawat; }
    
    public abstract void cekMesin();
    public abstract void simpanKeDatabase();
}