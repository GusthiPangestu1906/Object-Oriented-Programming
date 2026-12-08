# PC Builder Tycoon - Core Engine v1.0

## Tim Pengembang
- Gusthi Pangestu
- Nadina Nur Fadhilah

## Deskripsi Singkat Arsitektur
- Arsitektur kami menggunakan interface `Component` untuk mengimplementasikan **Polimorfisme**, memungkinkan class `PC` memproses semua komponen (`CPU`, `SSD`, `Mouse`) secara seragam.
- Relasi utama adalah **Composition** (untuk Komponen Inti seperti `CPU`) dan **Aggregation** (untuk Periferal seperti `Mouse`), membedakan *lifecycle* objek secara jelas.
- Prinsip **Single Responsibility Principle (SRP)** diterapkan melalui refactoring *Move Method* di Misi 2, memastikan logika pelaporan (`generateReport`) tinggal di class yang memiliki datanya (`PC`), sehingga meningkatkan **Kohesi**.

## Progres Desain dan Evolusi Arsitektur

### 1. Desain Awal (Misi 1 - Konfigurasi Sederhana)
Pada desain awal, class `PC` menggunakan satu koleksi (`installedComponents: List<Component>`) dan relasi diilustrasikan sebagai Agregasi sederhana (garis lurus) untuk memenuhi *Core Requirement* penghitungan harga. Fokus utama adalah Polimorfisme pada `Component.getPrice()`.

### 2. Desain Final (Misi 2, 3, 4 - Arsitektur Matang)
Setelah proses refactoring dan audit, arsitektur dikembangkan:
- **Perbedaan Relasi Diperjelas:** Kode dibuat untuk membedakan perlakuan antara *Composition* (`CPU`, `Motherboard`) dan *Aggregation* (Periferal) meskipun keduanya dikelola dalam class `PC`; hal ini dilakukan untuk menyempurnakan lagi logika dari auditor sebelumnya yang berhasil di-nego.
- **Penerapan SRP & Kohesi:** Metode `generateReport()` dipindahkan dari class `PCReportGenerator` ke class `PC`. Pemindahan ini menghapus *code smell* *Feature Envy* yang menyebabkan *tight coupling* dan secara dramatis meningkatkan Kohesi (keterkaitan fungsional) pada class `PC` (dramatis karena perlu perjuangan nego sama auditornya dulu).
- **Immutability:** Semua field penting pada komponen (`model`, `price`) dijadikan `private final` untuk menjamin integritas konfigurasi (*immutability*).

## Status Rilis
- **Versi:** `v1.0` (Final Build)
- **Status:** Kode telah diintegrasikan sepenuhnya, *Core Requirements* terpenuhi, dan telah lolos *regression testing*.

## Personal Reflection (Refleksi Anggota Tim)

### Oleh: Gusthi Pangestu
1. **Momen "Aha!" Terbesar:** Momen "Aha!" terbesar saya terjadi saat melakukan *Move Method* pada Misi 2. Awalnya, saya berpikir `PCReportGenerator` harus ada untuk membuat laporan. Namun, ketika saya memindahkan logika `generateReport()` ke class `PC`, saya baru menyadari bahwa method tersebut secara alamiah harus tinggal bersama data yang diaksesnya (`cpu`, `motherboard`, `ramSticks`). Ini membuat saya benar-benar memahami bahwa *High Cohesion* dan *Single Responsibility Principle (SRP)* bukanlah aturan teoritis, tetapi alat praktis untuk membuat kode lebih mudah dipelihara (*maintainable*).
2. **Kelemahan Terbesar Saya:** Kelemahan terbesar yang paling tidak saya antisipasi adalah serangan yang menargetkan ketiadaan *Composition* di awal. Kelemahan ini bisa ada dalam desain awal karena saya hanya fokus pada fungsionalitas (`getPrice()`) tanpa memikirkan relasi data komponen itu sendiri.
3. **Skill Baru Paling Berharga:** Skill baru yang paling berharga adalah *Refactoring Manual*. Kemampuan untuk mengidentifikasi *code smell* spesifik seperti *Feature Envy* dan tahu persis pola desain mana (seperti *Move Method*) yang harus diterapkan untuk memperbaikinya, adalah sangat berguna.

### Oleh: Nadina Nur Fadhilah
1. **Momen "Aha!" Terbesar:** Momen "Aha!" terbesar saya terjadi saat melakukan proses refactoring pada tahap 2, yaitu pada class `Customer` dan `SalesReport`. Saya baru benar-benar memahami bagaimana refactoring dapat memperbaiki struktur kode tanpa mengubah fungsionalitas program dan kode menjadi lebih mudah dibaca, dikelola, dan dikembangkan. Dari situ saya merasa konsep *clean code* dan prinsip *object-oriented design* seperti *single responsibility* dan *encapsulation* menjadi jauh lebih jelas dan "klik".
2. **Kelemahan Terbesar:** Kelemahan terbesar tim kami saat menjadi Blue Team adalah adanya serangan dari Tim 8 yang menemukan redundansi kode akibat atribut yang sama di beberapa class. Serangan ini sudah kami sadari sejak awal perancangan, tetapi tidak kami perbaiki karena menganggapnya bukan masalah besar. Akibatnya, desain awal kami kurang efisien dan menyebabkan duplikasi logika.
3. **Skill Baru Paling Berharga:** Dari seluruh rangkaian aktivitas, keterampilan yang paling berharga menurut saya adalah kemampuan dalam melakukan *audit kode*. Skill ini sangat penting untuk dunia kerja maupun magang, karena melalui *code audit* kita belajar untuk menganalisis kualitas kode secara objektif, menemukan potensi bug, masalah efisiensi, serta memahami gaya penulisan kode yang baik. Selain itu, kemampuan audit juga membantu meningkatkan kolaborasi dalam tim karena kita bisa memberikan masukan konstruktif terhadap kode rekan kerja secara terstruktur.
