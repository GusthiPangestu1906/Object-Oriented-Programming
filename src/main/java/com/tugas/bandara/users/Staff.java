package com.tugas.bandara.users;

public class Staff extends Person {
    
    protected double gaji;
    protected String shift;

    public Staff(String id, String namaLengkap, String noTelp, double gaji, String shift) {
        super(id, namaLengkap, noTelp);
        this.gaji = gaji;
        this.shift = shift;
    }

    public void absenMasuk() {
        System.out.println("Staff " + this.namaLengkap + " absen masuk shift " + this.shift);
    }
    
    @Override
    public String getInfo() {
        return "Staff: " + this.namaLengkap + " (Shift: " + this.shift + ")";
    }
}