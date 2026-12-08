# Stellar Airport System — Object-Oriented Programming (Java)

Sistem Manajemen Bandara Terintegrasi berbasis **Java** yang menggabungkan konsep **Object-Oriented Programming (OOP)**, database relasional (**PostgreSQL**), serta dua antarmuka pengguna (**Java Swing GUI** dan **Console CLI**).

## 1. Struktur Proyek
- **`src/main/java/com/tugas/bandara/`** — Source code utama aplikasi *Stellar Airport System* (Maven).
- **`M10_TIM-3_GUSTHI_NADINA/`** — Proyek tugas modul 10.
- **`pom.xml`** — Konfigurasi dependensi dan build Maven.
- **Class Diagram:** [Project_UAS PBO.drawio (6).png](Project_UAS%20PBO.drawio%20(6).png)

## 2. Fitur Utama

### Panel Admin (Administrator)
- **Manajemen Aset & Infrastruktur:** Menambah maskapai, pesawat (*Jet* / *Propeller*), bandara, dan terminal.
- **Manajemen SDM:** Mendaftarkan pilot beserta detail lisensi dan gaji.
- **Penerbitan Jadwal:** Membuat jadwal penerbangan baru dengan memilih pesawat, pilot, dan terminal yang tersedia (kota asal otomatis `Surabaya (SUB)`).
- **Kontrol Integritas Data:** Validasi duplikasi ID/kode serta proteksi *foreign key* saat menghapus pesawat/pilot yang masih aktif di jadwal.

### Panel Penumpang (User)
- **Registrasi Mandiri:** Pendaftaran akun penumpang baru.
- **Cek Jadwal Real-time:** Melihat daftar penerbangan tersedia beserta harga dan terminal.
- **Booking Tiket & Riwayat:** Pemesanan tiket dengan validasi kode booking unik, perhitungan total harga (harga dasar + PPN), dan riwayat transaksi.

## 3. Konsep OOP yang Diterapkan
- **Encapsulation:** Pembatasan akses field dan validasi data pada entitas domain.
- **Inheritance & Polymorphism:** Hierarki kelas `Person` (*abstract*) dan jenis pesawat yang berbagi kontrak perilaku.
- **Database Integration:** Koneksi terpusat ke **PostgreSQL** untuk antarmuka GUI (Java Swing) dan CLI.
