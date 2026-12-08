package com.tugas.bandara.flights;

import com.tugas.bandara.assets.Pesawat; 

public class PenerbanganInternasional extends Penerbangan {

    private String syaratVisa;
    private double pajakImigrasi;

    public PenerbanganInternasional(String nomorPenerbangan, String kotaAsal, String kotaTujuan, double hargaDasar, Pesawat pesawat, String syaratVisa) {
        super(nomorPenerbangan, kotaAsal, kotaTujuan, hargaDasar, pesawat);
        this.syaratVisa = syaratVisa;
        this.pajakImigrasi = 150000; 
    }
    
    @Override
    public double hitungTotalHarga() {
        return this.hargaDasar + this.pajakImigrasi;
    }
}