package com.tugas.bandara.infrastructure;

import com.tugas.bandara.database.KoneksiDB;
import java.sql.*;

public class Terminal {
    private String namaTerminal;
    private int jumlahGate;
    private String kodeBandara; 

    public Terminal(String namaTerminal, int jumlahGate, String kodeBandara) {
        this.namaTerminal = namaTerminal;
        this.jumlahGate = jumlahGate;
        this.kodeBandara = kodeBandara;
    }
    
    // Getter diperlukan oleh MainFrame
    public String getNamaTerminal() { return namaTerminal; }
    public int getJumlahGate() { return jumlahGate; }

    public void simpanKeDatabase() {
        String sql = "INSERT INTO terminal (nama_terminal, jumlah_gate, kode_bandara) VALUES (?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, this.namaTerminal);
            stmt.setInt(2, this.jumlahGate);
            stmt.setString(3, this.kodeBandara);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Gagal simpan terminal: " + e.getMessage());
        }
    }
}