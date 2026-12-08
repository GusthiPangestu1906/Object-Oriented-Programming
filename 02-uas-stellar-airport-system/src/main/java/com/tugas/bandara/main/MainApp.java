package com.tugas.bandara.main;

import com.tugas.bandara.assets.*;
import com.tugas.bandara.database.KoneksiDB;
import com.tugas.bandara.flights.*;
import com.tugas.bandara.infrastructure.*;
import com.tugas.bandara.transaction.Tiket;
import com.tugas.bandara.users.*;

import java.sql.*;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class MainApp {

    private static Scanner scanner = new Scanner(System.in);
    private static NumberFormat kursIndo = NumberFormat.getInstance(new Locale("id", "ID"));

    public static void main(String[] args) {
        Connection conn = KoneksiDB.getConnection();
        if (conn == null) {
            System.out.println("Gagal koneksi database.");
            return;
        }
        System.out.println("Database Terhubung!");

        while (true) {
            System.out.println("\n=======================================");
            System.out.println("   SISTEM MANAJEMEN BANDARA (CONSOLE)  ");
            System.out.println("=======================================");
            System.out.println("1. Login sebagai ADMIN");
            System.out.println("2. Login sebagai PENUMPANG");
            System.out.println("0. Keluar");
            System.out.print(">> Pilih menu: ");

            String input = scanner.nextLine();
            if (input.equals("1")) menuAdminUtama();
            else if (input.equals("2")) menuPenumpangUtama();
            else if (input.equals("0")) break;
            else System.out.println("Pilihan tidak valid.");
        }
    }

    // --- MENU ADMIN ---
    private static void menuAdminUtama() {
        while (true) {
            System.out.println("\n=== DASHBOARD ADMIN ===");
            System.out.println("1. Kelola Maskapai");
            System.out.println("2. Kelola Infrastruktur (Bandara/Terminal)");
            System.out.println("3. Kelola Penumpang");
            System.out.println("4. Kelola Pilot");
            System.out.println("5. Kelola Pesawat");
            System.out.println("6. Kelola Jadwal Penerbangan");
            System.out.println("0. Logout");
            System.out.print(">> Pilih: ");
            
            String input = scanner.nextLine();
            switch (input) {
                case "1": subMenuMaskapai(); break;
                case "2": subMenuInfrastruktur(); break;
                case "3": subMenuPenumpang(); break;
                case "4": subMenuPilot(); break;
                case "5": subMenuPesawat(); break;
                case "6": subMenuJadwal(); break;
                case "0": return;
            }
        }
    }
    
    private static void subMenuMaskapai() {
        System.out.println("\n[1] Tambah Maskapai | [2] Lihat Daftar");
        if(scanner.nextLine().equals("1")) adminTambahMaskapai(); else lihatTabel("maskapai");
    }
    private static void subMenuInfrastruktur() {
        System.out.println("\n[1] Tambah Bandara | [2] Tambah Terminal | [3] Lihat Bandara | [4] Lihat Terminal");
        String p = scanner.nextLine();
        if(p.equals("1")) adminTambahBandara(); else if(p.equals("2")) adminTambahTerminal();
        else if(p.equals("3")) lihatTabel("bandara"); else if(p.equals("4")) lihatTabel("terminal");
    }
    // ADMIN HANYA BISA HAPUS DAN LIHAT PENUMPANG
    private static void subMenuPenumpang() {
        System.out.println("\n[1] Hapus Penumpang | [2] Lihat Daftar");
        String p = scanner.nextLine();
        if(p.equals("1")) adminHapusPenumpang(); else if (p.equals("2")) lihatTabel("penumpang");
    }
    private static void subMenuPilot() {
        System.out.println("\n[1] Tambah Pilot | [2] Lihat Daftar");
        if(scanner.nextLine().equals("1")) adminTambahPilot(); else lihatTabel("pilot_view");
    }
    private static void subMenuPesawat() {
        System.out.println("\n[1] Tambah Pesawat | [2] Update Status | [3] Lihat Daftar");
        String p = scanner.nextLine();
        if(p.equals("1")) adminTambahPesawat(); else if(p.equals("2")) adminUpdateStatusPesawat(); else lihatTabel("pesawat");
    }
    private static void subMenuJadwal() {
        System.out.println("\n[1] Terbitkan Jadwal Baru | [2] Lihat Jadwal");
        if(scanner.nextLine().equals("1")) adminTambahJadwal(); else lihatTabel("penerbangan");
    }

    // --- MENU PENUMPANG ---
    private static void menuPenumpangUtama() {
        while (true) {
            System.out.println("\n=== DASHBOARD PENUMPANG ===");
            System.out.println("1. Registrasi Akun");
            System.out.println("2. Lihat Jadwal Penerbangan");
            System.out.println("3. Booking Tiket");
            System.out.println("4. Riwayat Tiket Saya");
            System.out.println("0. Logout");
            System.out.print(">> Pilih: ");
            
            String input = scanner.nextLine();
            switch (input) {
                case "1": adminTambahPenumpang(); break; // Reuse logic registrasi
                case "2": lihatTabel("penerbangan"); break;
                case "3": penumpangBooking(); break;
                case "4": penumpangHistory(); break;
                case "0": return;
            }
        }
    }

    // --- LOGIKA INPUT ---

    private static void adminTambahMaskapai() {
        System.out.print("Kode Maskapai (GA): "); String k = scanner.nextLine();
        System.out.print("Nama Maskapai: "); String n = scanner.nextLine();
        new Maskapai(k, n).simpanKeDatabase();
        System.out.println("Sukses!");
    }
    
    private static void adminTambahBandara() {
        System.out.print("Kode (CGK): "); String k = scanner.nextLine();
        System.out.print("Kota: "); String ko = scanner.nextLine();
        System.out.print("Nama: "); String n = scanner.nextLine();
        new Bandara(k, ko, n).simpanKeDatabase();
        System.out.println("Sukses!");
    }

    private static void adminTambahTerminal() {
        lihatTabel("bandara");
        System.out.print("Kode Bandara Induk: "); String k = scanner.nextLine();
        System.out.print("Nama Terminal: "); String n = scanner.nextLine();
        System.out.print("Jumlah Gate: "); int g = Integer.parseInt(scanner.nextLine());
        new Terminal(n, g, k).simpanKeDatabase();
        System.out.println("Sukses!");
    }

    // Method ini digunakan untuk REGISTRASI (bukan admin add)
    private static void adminTambahPenumpang() {
        System.out.print("ID (P001): "); String id = scanner.nextLine();
        if(cekIdAda("penumpang","id_penumpang",id)) { System.out.println("ID Ada!"); return; }
        System.out.print("Nama: "); String nm = scanner.nextLine();
        System.out.print("Telp: "); String t = scanner.nextLine();
        System.out.print("Paspor: "); String p = scanner.nextLine();
        System.out.print("Kursi Roda (y/n): "); boolean c = scanner.nextLine().equalsIgnoreCase("y");
        new Penumpang(id, nm, t, p, c).simpanKeDatabase();
        System.out.println("Sukses!");
    }
    
    private static void adminHapusPenumpang() {
        System.out.print("ID Penumpang: "); String id = scanner.nextLine();
        try (Connection c=KoneksiDB.getConnection(); PreparedStatement s=c.prepareStatement("DELETE FROM penumpang WHERE id_penumpang=?")) {
            s.setString(1, id); s.executeUpdate(); System.out.println("Dihapus (jika ada).");
        } catch(SQLException e) { System.out.println("Gagal: " + e.getMessage()); }
    }

    private static void adminTambahPilot() {
        System.out.print("ID Staff: "); String id = scanner.nextLine();
        if(cekIdAda("staff","id_staff",id)) { System.out.println("ID Ada!"); return; }
        System.out.print("Nama: "); String nm = scanner.nextLine();
        System.out.print("Telp: "); String t = scanner.nextLine();
        System.out.print("Gaji: "); double g = Double.parseDouble(scanner.nextLine());
        System.out.print("Shift: "); String sh = scanner.nextLine();
        System.out.print("Lisensi: "); String l = scanner.nextLine();
        new Pilot(id, nm, t, g, sh, l).simpanKeDatabase();
        System.out.println("Sukses!");
    }

    private static void adminTambahPesawat() {
        System.out.print("Kode (PK-XX): "); String k = scanner.nextLine();
        if(cekIdAda("pesawat","kode_pesawat",k)) { System.out.println("Kode Ada!"); return; }
        lihatTabel("maskapai");
        System.out.print("Kode Maskapai: "); String m = scanner.nextLine();
        System.out.print("Kapasitas: "); int cap = Integer.parseInt(scanner.nextLine());
        System.out.print("Status: "); String stat = scanner.nextLine();
        System.out.print("Tipe (1.JET / 2.PROP): "); String t = scanner.nextLine();
        if(t.equals("1")) {
            System.out.print("Jml Mesin: "); int ex = Integer.parseInt(scanner.nextLine());
            new PesawatJet(k, cap, stat, ex, m).simpanKeDatabase();
        } else {
            System.out.print("Diameter: "); double ex = Double.parseDouble(scanner.nextLine());
            new PesawatPropeller(k, cap, stat, ex, m).simpanKeDatabase();
        }
        System.out.println("Sukses!");
    }

    private static void adminUpdateStatusPesawat() {
        System.out.print("Kode Pesawat: "); String k = scanner.nextLine();
        System.out.print("Status Baru: "); String s = scanner.nextLine();
        try (Connection c=KoneksiDB.getConnection(); PreparedStatement st=c.prepareStatement("UPDATE pesawat SET status=? WHERE kode_pesawat=?")) {
            st.setString(1, s); st.setString(2, k); st.executeUpdate(); System.out.println("Updated.");
        } catch(Exception e) {}
    }

    private static void adminTambahJadwal() {
        try {
            System.out.print("No Penerbangan: "); String no = scanner.nextLine();
            System.out.print("Asal: "); String asal = scanner.nextLine();
            System.out.print("Tujuan: "); String tuj = scanner.nextLine();
            
            lihatTabel("pesawat_ready");
            System.out.print("Kode Pesawat: "); String kp = scanner.nextLine();
            
            lihatTabel("pilot_view");
            System.out.print("ID Pilot: "); String ip = scanner.nextLine();
            
            System.out.print("Harga Dasar: "); double h = Double.parseDouble(scanner.nextLine());
            System.out.print("Jenis (DOMESTIK/INTERNASIONAL): "); String j = scanner.nextLine().toUpperCase();
            
            System.out.print("Terminal/Gate: "); String term = scanner.nextLine();
            
            String sql = "INSERT INTO penerbangan (nomor_penerbangan, kode_pesawat, kota_asal, kota_tujuan, harga_dasar, jenis_penerbangan, pajak_lokal, pajak_imigrasi, syarat_visa, id_pilot, terminal_gate) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (Connection c=KoneksiDB.getConnection(); PreparedStatement s=c.prepareStatement(sql)) {
                s.setString(1,no); s.setString(2,kp); s.setString(3,asal); s.setString(4,tuj); s.setDouble(5,h); s.setString(6,j);
                if(j.equals("DOMESTIK")) { s.setDouble(7, h*0.1); s.setObject(8,null); } 
                else { s.setObject(7,null); s.setDouble(8, h*0.2); }
                s.setObject(9, null); s.setString(10, ip); 
                s.setString(11, term); 
                s.executeUpdate();
                System.out.println("Jadwal Terbit!");
            }
        } catch(Exception e) { System.out.println("Error: " + e.getMessage()); }
    }

    private static void penumpangBooking() {
        lihatTabel("penerbangan");
        System.out.print("ID Penumpang: "); String id = scanner.nextLine();
        System.out.print("No Penerbangan: "); String no = scanner.nextLine();
        System.out.print("Kode Booking: "); String kb = scanner.nextLine();
        System.out.print("Kursi: "); String ku = scanner.nextLine();
        
        Penumpang p = getPenumpang(id);
        Penerbangan f = getPenerbangan(no);
        if(p!=null && f!=null) {
            new Tiket(kb, p, f, ku).simpanKeDatabase();
            System.out.println("Sukses! Total: " + kursIndo.format(f.hitungTotalHarga()));
        } else {
            System.out.println("Data salah.");
        }
    }
    
    private static void penumpangHistory() {
        System.out.print("ID Penumpang: "); String id = scanner.nextLine();
        lihatTabel("history:" + id);
    }

    // --- HELPERS ---
    private static void lihatTabel(String t) {
        String q = "";
        if(t.equals("maskapai")) q="SELECT * FROM maskapai";
        else if(t.equals("bandara")) q="SELECT * FROM bandara";
        else if(t.equals("terminal")) q="SELECT * FROM terminal";
        else if(t.equals("penumpang")) q="SELECT * FROM penumpang";
        else if(t.equals("pilot_view")) q="SELECT * FROM pilot p JOIN staff s ON p.id_staff=s.id_staff";
        else if(t.equals("pesawat")) q="SELECT p.*, m.nama_maskapai FROM pesawat p LEFT JOIN maskapai m ON p.kode_maskapai=m.kode_maskapai";
        else if(t.equals("pesawat_ready")) q="SELECT * FROM pesawat WHERE status='Ready'";
        else if(t.equals("penerbangan")) q="SELECT pn.*, s.nama_lengkap as pilot FROM penerbangan pn LEFT JOIN staff s ON pn.id_pilot=s.id_staff";
        else if(t.startsWith("history:")) q="SELECT * FROM tiket WHERE id_penumpang='"+t.split(":")[1]+"'";

        try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery(q)) {
            System.out.println("\n--- DATA ---");
            while(rs.next()) {
                if(t.equals("penerbangan")) {
                    String trm = rs.getString("terminal_gate")==null?"-":rs.getString("terminal_gate");
                    String plt = rs.getString("pilot")==null?"-":rs.getString("pilot");
                    System.out.printf("%s | %s->%s | Pilot:%s | Term:%s | Rp%s\n", rs.getString(1), rs.getString(3), rs.getString(4), plt, trm, kursIndo.format(rs.getDouble(5)));
                } else {
                    System.out.println(rs.getString(1) + " | " + rs.getString(2));
                }
            }
            System.out.println("------------");
        } catch(Exception e) {}
    }

    private static boolean cekIdAda(String t, String c, String v) {
        try (Connection x = KoneksiDB.getConnection(); PreparedStatement s = x.prepareStatement("SELECT 1 FROM "+t+" WHERE "+c+"=?")) {
            s.setString(1, v); return s.executeQuery().next();
        } catch (SQLException e) { return false; }
    }
    private static Penumpang getPenumpang(String id) {
        try (Connection c = KoneksiDB.getConnection(); PreparedStatement s = c.prepareStatement("SELECT * FROM penumpang WHERE id_penumpang=?")) {
            s.setString(1, id); ResultSet rs = s.executeQuery();
            if (rs.next()) return new Penumpang(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5));
        } catch (SQLException e) {} return null;
    }
    private static Penerbangan getPenerbangan(String no) {
        try (Connection c = KoneksiDB.getConnection()) {
            PreparedStatement s = c.prepareStatement("SELECT * FROM penerbangan WHERE nomor_penerbangan=?"); s.setString(1, no); ResultSet rs = s.executeQuery();
            if (rs.next()) {
                Pesawat p = new PesawatJet(rs.getString("kode_pesawat"), 0, "", 0, "-"); 
                if (rs.getString("jenis_penerbangan").equals("DOMESTIK")) return new PenerbanganDomestik(no, rs.getString("kota_asal"), rs.getString("kota_tujuan"), rs.getDouble("harga_dasar"), p);
                else return new PenerbanganInternasional(no, rs.getString("kota_asal"), rs.getString("kota_tujuan"), rs.getDouble("harga_dasar"), p, rs.getString("syarat_visa"));
            }
        } catch (SQLException e) {} return null;
    }
}