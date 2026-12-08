<div align="center">

✈️ STELLAR AIRPORT SYSTEM

Sistem Manajemen Bandara Terintegrasi

Dibuat oleh : Gusthi Pangestu | Kelas : D4 IT D

"Proyek ini dirancang dan dibangun sebagai tugas akhir (UAS) Praktikum Pemrograman Berorientasi Objek (PBO), yang menggabungkan konsep OOP, Database Relasional, dan Antarmuka Pengguna (GUI & Console)."

</div>


📖 Tentang Proyek Ini

Stellar Airport System adalah aplikasi manajemen bandara yang saya kembangkan untuk mendigitalkan operasional penerbangan. Sistem ini tidak hanya sekadar mencatat data, tetapi juga menjaga integritas data (validasi input ganda, relasi antar entitas) dan membedakan hak akses pengguna.

Aplikasi ini memiliki dua antarmuka yang terhubung ke satu database PostgreSQL yang sama:

GUI (Java Swing): Untuk pengalaman pengguna yang visual dan interaktif.

Console (CLI): Sebagai bukti pemahaman logika dasar input/output Java.

🌟 Fitur Unggulan yang Saya Bangun

Saya membagi sistem ini menjadi dua aktor utama untuk mensimulasikan kondisi nyata:

1. 👮 Panel Admin (Administrator)

Admin memiliki kendali penuh atas data master.

- Manajemen Aset & Infrastruktur:

Menambah Maskapai & Pesawat (Jet/Propeller).

Mengelola Data Bandara & Terminal.

- Manajemen SDM:

Mendaftarkan Pilot dengan detail lisensi dan gaji.

- Penerbitan Jadwal:

Membuat jadwal penerbangan baru dengan memilih Pesawat, Pilot, dan Terminal yang tersedia.

- Otomatisasi: Kota Asal otomatis diset "Surabaya (SUB)".

- Kontrol Integritas Data:

Cek Duplikasi: Sistem akan menolak jika Admin mencoba memasukkan ID/Kode yang sudah ada (misal: Kode Pesawat Kembar).

Hapus Aman: Admin tidak bisa sembarangan menghapus Pesawat/Pilot yang sedang bertugas di jadwal aktif (Foreign Key Protection).

2. ✈️ Panel Penumpang (User)

- Penumpang dapat berinteraksi dengan sistem secara mandiri.

- Registrasi Mandiri: Mendaftar akun penumpang baru.

- Cek Jadwal Real-time: Melihat penerbangan yang tersedia lengkap dengan info harga dan terminal.

- Booking Tiket:

Memesan tiket penerbangan.

Validasi Kode Booking (tidak boleh ganda).

Perhitungan Total Harga (Harga Dasar + Pajak PPN).

Riwayat Transaksi: Melihat tiket yang sudah dibeli.


📐 Struktur & Relasi Class (Diagram Penjelasan)

Agar logika program mudah dipahami, saya merancang relasi antar-class sebagai berikut:

1. Pewarisan (Inheritance)

Person (Abstract) adalah induk dari:

Staff (Pegawai Bandara).

Penumpang (Pengguna Jasa).

Pilot (Turunan dari Staff, memiliki lisensi terbang).

Pesawat (Abstract) adalah induk dari:

PesawatJet (Punya jumlah mesin).

PesawatPropeller (Punya diameter baling-baling).

Penerbangan (Abstract) adalah induk dari:

PenerbanganDomestik (Pajak lokal).

PenerbanganInternasional (Pajak imigrasi & Visa).

2. Asosiasi & Ketergantungan

Tiket bergantung pada data Penumpang dan Penerbangan (Booking tidak bisa terjadi tanpa keduanya).

Penerbangan menggunakan Pesawat dan Pilot untuk beroperasi.

Terminal adalah bagian dari Bandara.

Pesawat dimiliki oleh Maskapai.

(Semua class terhubung ke KoneksiDB untuk persistensi data).

🛠️ Teknologi

Bahasa: Java (JDK 17+).

Database: PostgreSQL.

Driver: JDBC (postgresql-42.7.3.jar).

IDE: Apache NetBeans.

🚀 Cara Menjalankan (How-to-Run)

1. Siapkan Database

Jalankan script SQL berikut di pgAdmin untuk membuat struktur tabel yang saya rancang:

-- 1. Tabel Maskapai
CREATE TABLE maskapai (kode_maskapai VARCHAR(10) PRIMARY KEY, nama_maskapai VARCHAR(100));

-- 2. Tabel Bandara & Terminal
CREATE TABLE bandara (kode_bandara VARCHAR(20) PRIMARY KEY, kota VARCHAR(50), nama_bandara VARCHAR(100));
CREATE TABLE terminal (id_terminal SERIAL PRIMARY KEY, kode_bandara VARCHAR(20), nama_terminal VARCHAR(50), jumlah_gate INT, FOREIGN KEY (kode_bandara) REFERENCES bandara(kode_bandara));

-- 3. Tabel Staff & Pilot
CREATE TABLE staff (id_staff VARCHAR(20) PRIMARY KEY, nama_lengkap VARCHAR(100), no_telp VARCHAR(20), gaji DOUBLE PRECISION, shift VARCHAR(20));
CREATE TABLE pilot (id_staff VARCHAR(20) PRIMARY KEY, lisensi_terbang VARCHAR(50), jam_terbang INT DEFAULT 0, FOREIGN KEY (id_staff) REFERENCES staff(id_staff));

-- 4. Tabel Pesawat
CREATE TABLE pesawat (kode_pesawat VARCHAR(20) PRIMARY KEY, kode_maskapai VARCHAR(10), kapasitas INT, status VARCHAR(20), tipe_pesawat VARCHAR(15), jumlah_mesin INT, diameter_baling DOUBLE PRECISION, FOREIGN KEY (kode_maskapai) REFERENCES maskapai(kode_maskapai));

-- 5. Tabel Penerbangan
CREATE TABLE penerbangan (nomor_penerbangan VARCHAR(20) PRIMARY KEY, kode_pesawat VARCHAR(20), kota_asal VARCHAR(50), kota_tujuan VARCHAR(50), harga_dasar DOUBLE PRECISION, jenis_penerbangan VARCHAR(20), pajak_lokal DOUBLE PRECISION, pajak_imigrasi DOUBLE PRECISION, syarat_visa VARCHAR(100), id_pilot VARCHAR(20), terminal_gate VARCHAR(50), FOREIGN KEY (kode_pesawat) REFERENCES pesawat(kode_pesawat), FOREIGN KEY (id_pilot) REFERENCES pilot(id_staff));

-- 6. Tabel Penumpang & Tiket
CREATE TABLE penumpang (id_penumpang VARCHAR(20) PRIMARY KEY, nama_lengkap VARCHAR(100), no_telp VARCHAR(20), no_paspor VARCHAR(30), butuh_kursi_roda BOOLEAN);
CREATE TABLE tiket (kode_booking VARCHAR(20) PRIMARY KEY, nomor_penerbangan VARCHAR(20), id_penumpang VARCHAR(20), nomor_kursi VARCHAR(10), total_harga DOUBLE PRECISION, FOREIGN KEY (nomor_penerbangan) REFERENCES penerbangan(nomor_penerbangan), FOREIGN KEY (id_penumpang) REFERENCES penumpang(id_penumpang));

-- Data Awal (Seed)
INSERT INTO bandara VALUES ('SG-001', 'Surabaya', 'Stellar Airport');


2. Jalankan Aplikasi

Buka proyek di NetBeans.

Atur environment variable `DB_PASSWORD` dengan password PostgreSQL Anda sebelum menjalankan aplikasi. Di PowerShell:

```powershell
$env:DB_PASSWORD = "password PostgreSQL Anda"
```

Klik kanan file MainFrame.java > Run File untuk mode GUI.

(Opsional) Klik kanan file MainApp.java > Run File untuk mode Console.

Terima kasih telah meninjau proyek saya!