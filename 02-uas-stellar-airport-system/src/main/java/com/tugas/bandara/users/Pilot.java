package com.tugas.bandara.users;

import com.tugas.bandara.database.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Pilot extends Staff {

    private String lisensiTerbang;
    private int jamTerbang;

    public Pilot(String id, String namaLengkap, String noTelp, double gaji, String shift, String lisensiTerbang) {
        super(id, namaLengkap, noTelp, gaji, shift);
        this.lisensiTerbang = lisensiTerbang;
        this.jamTerbang = 0; // Default
    }
    
    public void terbangkanPesawat() {
        this.jamTerbang += 5; // Contoh nambah jam terbang
        System.out.println("Pilot " + this.namaLengkap + " menerbangkan pesawat.");
    }

    @Override
    public String getInfo() {
        return "Pilot: " + this.namaLengkap + " (Lisensi: " + this.lisensiTerbang + ")";
    }
    
    public void simpanKeDatabase() {
        String sqlStaff = "INSERT INTO staff (id_staff, nama_lengkap, no_telp, gaji, shift) VALUES (?, ?, ?, ?, ?)";
        String sqlPilot = "INSERT INTO pilot (id_staff, lisensi_terbang, jam_terbang) VALUES (?, ?, ?)";
        
        try (Connection conn = KoneksiDB.getConnection()) {
            try (PreparedStatement stmt = conn.prepareStatement(sqlStaff)) {
                stmt.setString(1, this.id);
                stmt.setString(2, this.namaLengkap);
                stmt.setString(3, this.noTelp);
                stmt.setDouble(4, this.gaji);
                stmt.setString(5, this.shift);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement(sqlPilot)) {
                stmt.setString(1, this.id);
                stmt.setString(2, this.lisensiTerbang);
                stmt.setInt(3, this.jamTerbang);
                stmt.executeUpdate();
            }
            System.out.println("Data pilot " + this.namaLengkap + " berhasil disimpan!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}