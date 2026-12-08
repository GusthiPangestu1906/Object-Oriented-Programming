package com.tugas.bandara.flights;

import com.tugas.bandara.assets.Pesawat; // Import Pesawat

public class PenerbanganDomestik extends Penerbangan {

    private double pajakLokal;

    public PenerbanganDomestik(String nomorPenerbangan, String kotaAsal, String kotaTujuan, double hargaDasar, Pesawat pesawat) {
        super(nomorPenerbangan, kotaAsal, kotaTujuan, hargaDasar, pesawat);
        this.pajakLokal = this.hargaDasar * 0.11; // Otomatis hitung PPN 11%
    }

    @Override
    public double hitungTotalHarga() {
        return this.hargaDasar + this.pajakLokal;
    }
}