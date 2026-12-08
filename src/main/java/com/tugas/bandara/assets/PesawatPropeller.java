package com.tugas.bandara.assets;

import com.tugas.bandara.database.KoneksiDB;
import java.sql.*;

public class PesawatPropeller extends Pesawat {

    private double diameterBaling;

    // Constructor Update: tambah kodeMaskapai
    public PesawatPropeller(String kodePesawat, int kapasitasKursi, String status, double diameterBaling, String kodeMaskapai) {
        super(kodePesawat, kapasitasKursi, status, kodeMaskapai);
        this.diameterBaling = diameterBaling;
    }
    
    @Override
    public void cekMesin() {
        System.out.println("Cek baling-baling...");
    }
    
    @Override
    public void simpanKeDatabase() {
        // SQL Update: insert kode_maskapai
        String sql = "INSERT INTO pesawat (kode_pesawat, kapasitas, status, tipe_pesawat, diameter_baling, kode_maskapai) VALUES (?, ?, ?, 'PROPELLER', ?, ?)";
        try (Connection conn = KoneksiDB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, this.kodePesawat);
            stmt.setInt(2, this.kapasitasKursi);
            stmt.setString(3, this.status);
            stmt.setDouble(4, this.diameterBaling);
            stmt.setString(5, this.kodeMaskapai); // <-- Set Maskapai
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Gagal simpan Propeller: " + e.getMessage());
        }
    }
}