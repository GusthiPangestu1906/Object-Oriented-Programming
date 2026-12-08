package com.tugas.bandara.infrastructure;

import com.tugas.bandara.database.KoneksiDB;
import java.sql.*;
import java.util.ArrayList;

public class Bandara {
    private String kodeBandara;
    private String kota;
    private String namaBandara;

    public Bandara(String kodeBandara, String kota, String namaBandara) {
        this.kodeBandara = kodeBandara;
        this.kota = kota;
        this.namaBandara = namaBandara;
    }

    public void simpanKeDatabase() {
        String sql = "INSERT INTO bandara (kode_bandara, kota, nama_bandara) VALUES (?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, this.kodeBandara);
            stmt.setString(2, this.kota);
            stmt.setString(3, this.namaBandara);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Gagal simpan bandara: " + e.getMessage());
        }
    }
}