package com.tugas.bandara.transaction;

import com.tugas.bandara.database.KoneksiDB;
import com.tugas.bandara.flights.Penerbangan;
import com.tugas.bandara.users.Penumpang;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Tiket {

    private String kodeBooking;
    private String nomorKursi;
    private Penumpang penumpang;
    private Penerbangan penerbangan;

    public Tiket(String kodeBooking, Penumpang penumpang, Penerbangan penerbangan, String nomorKursi) {
        this.kodeBooking = kodeBooking;
        this.penumpang = penumpang;
        this.penerbangan = penerbangan;
        this.nomorKursi = nomorKursi;
    }

    public void cetakTiket() {
        System.out.println("=== E-TIKET ===");
        System.out.println("Kode Booking: " + this.kodeBooking);
        System.out.println("Penumpang: " + this.penumpang.getInfo());
        System.out.println("Penerbangan: " + this.penerbangan.getNomorPenerbangan());
        System.out.println("Kursi: " + this.nomorKursi);
    }
    
    public void simpanKeDatabase() {
        String sql = "INSERT INTO tiket (kode_booking, nomor_penerbangan, id_penumpang, nomor_kursi, total_harga) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, this.kodeBooking);
            stmt.setString(2, this.penerbangan.getNomorPenerbangan()); 
            stmt.setString(3, this.penumpang.getId());
            stmt.setString(4, this.nomorKursi);
            stmt.setDouble(5, this.penerbangan.hitungTotalHarga()); 
            
            stmt.executeUpdate();
            System.out.println("Tiket " + this.kodeBooking + " berhasil disimpan!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}