package com.tugas.bandara.users;

import com.tugas.bandara.database.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Penumpang extends Person {

    private String noPaspor;
    private boolean butuhKursiRoda;

    public Penumpang(String id, String namaLengkap, String noTelp, String noPaspor, boolean butuhKursiRoda) {
        super(id, namaLengkap, noTelp);
        this.noPaspor = noPaspor;
        this.butuhKursiRoda = butuhKursiRoda;
    }

    public void checkIn() {
        System.out.println("Penumpang " + this.namaLengkap + " sedang check-in...");
    }

    @Override
    public String getInfo() {
        return "Penumpang: " + this.namaLengkap + " (ID: " + this.id + ")";
    }
    
    public void simpanKeDatabase() {
        String sql = "INSERT INTO penumpang (id_penumpang, nama_lengkap, no_telp, no_paspor, butuh_kursi_roda) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, this.id);
            stmt.setString(2, this.namaLengkap);
            stmt.setString(3, this.noTelp);
            stmt.setString(4, this.noPaspor);
            stmt.setBoolean(5, this.butuhKursiRoda);
            
            stmt.executeUpdate();
            System.out.println("Data penumpang " + this.namaLengkap + " berhasil disimpan!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}