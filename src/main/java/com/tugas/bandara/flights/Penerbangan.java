package com.tugas.bandara.flights;

import com.tugas.bandara.assets.Pesawat;

public abstract class Penerbangan {

    protected String nomorPenerbangan;
    protected String kotaAsal;
    protected String kotaTujuan;
    protected double hargaDasar;
    // Relasi Asosiasi: Penerbangan menggunakan sebuah Pesawat
    protected Pesawat pesawat;

    public Penerbangan(String nomorPenerbangan, String kotaAsal, String kotaTujuan, double hargaDasar, Pesawat pesawat) {
        this.nomorPenerbangan = nomorPenerbangan;
        this.kotaAsal = kotaAsal;
        this.kotaTujuan = kotaTujuan;
        this.hargaDasar = hargaDasar;
        this.pesawat = pesawat;
    }
    
    public String getNomorPenerbangan() {
        return this.nomorPenerbangan;
    }

    public abstract double hitungTotalHarga();
}