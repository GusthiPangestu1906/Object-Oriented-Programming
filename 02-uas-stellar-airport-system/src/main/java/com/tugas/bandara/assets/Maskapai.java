package com.tugas.bandara.assets;

import com.tugas.bandara.database.KoneksiDB;
import java.sql.*;
import java.util.ArrayList;

public class Maskapai {

    private String kodeMaskapai;
    private String namaMaskapai;
    private ArrayList<Pesawat> armada;

    public Maskapai(String kodeMaskapai, String namaMaskapai) {
        this.kodeMaskapai = kodeMaskapai;
        this.namaMaskapai = namaMaskapai;
        this.armada = new ArrayList<>();
    }
    
    public void simpanKeDatabase() {
        String sql = "INSERT INTO maskapai (kode_maskapai, nama_maskapai) VALUES (?, ?)";
        try (Connection conn = KoneksiDB.getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, this.kodeMaskapai);
            stmt.setString(2, this.namaMaskapai);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Gagal simpan maskapai: " + e.getMessage());
        }
    }
}