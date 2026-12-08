package com.tugas.bandara.assets;

import com.tugas.bandara.database.KoneksiDB;
import java.sql.*;

public class PesawatJet extends Pesawat {

    private int jumlahMesin;

    // Constructor Update: tambah kodeMaskapai
    public PesawatJet(String kodePesawat, int kapasitasKursi, String status, int jumlahMesin, String kodeMaskapai) {
        super(kodePesawat, kapasitasKursi, status, kodeMaskapai);
        this.jumlahMesin = jumlahMesin;
    }

    @Override
    public void cekMesin() {
        System.out.println("Cek mesin jet...");
    }
    
    @Override
    public void simpanKeDatabase() {
        // SQL Update: insert kode_maskapai
        String sql = "INSERT INTO pesawat (kode_pesawat, kapasitas, status, tipe_pesawat, jumlah_mesin, kode_maskapai) VALUES (?, ?, ?, 'JET', ?, ?)";
        try (Connection conn = KoneksiDB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, this.kodePesawat);
            stmt.setInt(2, this.kapasitasKursi);
            stmt.setString(3, this.status);
            stmt.setInt(4, this.jumlahMesin);
            stmt.setString(5, this.kodeMaskapai); // <-- Set Maskapai
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Gagal simpan Jet: " + e.getMessage());
        }
    }
}