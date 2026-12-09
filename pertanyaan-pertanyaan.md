# Daftar Pertanyaan Uji Lisan (Simulasi Dosen Penguji) — UAS PBO Kelas 2C

Disusun berdasarkan **Soal UAS Kelas 2C** (Studi Kasus: Sistem Pemesanan dan Penyewaan Fasilitas Olahraga Kampus). Setiap bagian mencakup **pertanyaan basic (konsep)** dan **pertanyaan langsung ke source code**, dilengkapi **Hint/Tips**.

---

## Bagian A — Abstract Class & Overloading

### 1. Pertanyaan Basic
1. Apa itu *abstract class* dan kenapa objeknya tidak bisa dibuat langsung menggunakan keyword `new`?
2. Apa perbedaan utama antara **overloading** dan **overriding**?

### 2. Pertanyaan ke Kode (`src/FasilitasOlahraga.java`)
1. Pada `FasilitasOlahraga.java`, kenapa `hitungBiaya(int durasi)` dibuat `abstract`, sedangkan `tampilkanInfo()` dan `hitungBiaya(int durasi, boolean anggota)` dibuat *konkret* (memiliki body)?
2. Pada baris `double biayaNormal = hitungBiaya(durasi);` di dalam `hitungBiaya(int durasi, boolean anggota)`, kenapa method `hitungBiaya(durasi)` bisa dipanggil padahal di class `FasilitasOlahraga` sendiri method tersebut tidak memiliki isi/body?

### Hint / Tips
- *Abstract class* berfungsi sebagai kerangka umum: aturan yang **berbeda di tiap turunan** dibuat `abstract`, sedangkan aturan yang **sama untuk semua** (misal diskon anggota 15%) cukup ditulis sekali di superclass.
- Saat program dijalankan (*runtime*), objek `this` yang mengeksekusi method tersebut bukanlah `FasilitasOlahraga`, melainkan objek dari salah satu class turunannya (`LapanganFutsal`, `LapanganBadminton`, atau `KolamRenang`).

---

## Bagian B — Inheritance & Overriding

### 1. Pertanyaan Basic
1. Apa fungsi *inheritance* (`extends`) dan keyword `super` di Java?
2. Kapan kita perlu melakukan **overriding** pada method milik class induk?

### 2. Pertanyaan ke Kode (`LapanganFutsal.java`, `LapanganBadminton.java`, `KolamRenang.java`)
1. Di dalam constructor `LapanganFutsal`, apa fungsi baris `super(kodeFasilitas, namaFasilitas, tarifPerJam);`? Apa yang terjadi jika baris tersebut dihapus?
2. Di dalam method `tampilkanInfo()` pada ketiga class turunan, kenapa kita tetap memanggil `super.tampilkanInfo();` padahal method tersebut sedang di-*override*?

### Hint / Tips
- Cek apakah `FasilitasOlahraga` memiliki constructor tanpa parameter (*default constructor*).
- Ingat prinsip *code reuse* untuk menghindari duplikasi penulisan output kode, nama, dan tarif di ketiga class turunan.

---

## Bagian C — Interface

### 1. Pertanyaan Basic
1. Apa itu *interface* dan apa perbedaannya dengan *abstract class*?
2. Apa kewajiban sebuah class ketika menuliskan `implements Reservable`?

### 2. Pertanyaan ke Kode (`src/Reservable.java` & Class Turunan)
1. Mengapa `Reservable` diimplementasikan pada masing-masing class turunan (`LapanganFutsal`, `LapanganBadminton`, `KolamRenang`) dan **bukan** di `FasilitasOlahraga`?
2. Bandingkan implementasi `cekJadwal(int durasi)` pada `LapanganBadminton` dan `KolamRenang`. Kenapa nama method-nya sama persis, tetapi perilakunya saat dipesan berulang kali berbeda?

### Hint / Tips
- Bayangkan suatu saat kampus menambahkan fasilitas baru yang **tidak perlu reservasi** (contoh: `JoggingTrack` terbuka untuk umum).
- Perhatikan perbedaan atribut status: `LapanganBadminton` memakai hitungan jumlah court (`jumlahLapangan - lapanganTerpakai`), sedangkan `KolamRenang` memakai boolean `sedangDipesan`.

---

## Bagian D — Polimorfisme (*Polymorphic Arguments* & *Heterogeneous Collection*)

### 1. Pertanyaan Basic
1. Apa yang dimaksud dengan **polimorfisme** di PBO?
2. Apa fungsi **polymorphic arguments** (parameter method bertipe class induk/interface) dan apa keuntungannya dibandingkan membuat method terpisah untuk setiap class turunan?

### 2. Pertanyaan ke Kode (`src/PengelolaReservasi.java` & `src/Main.java`)
1. Pada `kelolaReservasi(FasilitasOlahraga fasilitas, int durasi)`, bagian mana yang disebut **polymorphic argument**? Jika tanpa polimorfisme, berapa method `kelolaReservasi` yang harus dibuat di `PengelolaReservasi`?
2. Pada `ArrayList<FasilitasOlahraga> daftarFasilitas` (*heterogeneous collection*), kenapa objek `LapanganFutsal`, `LapanganBadminton`, dan `KolamRenang` bisa disimpan dalam satu list yang sama, lalu diproses cukup dengan **satu perulangan `for`**?

### Hint / Tips
- Pikirkan skalabilitas: jika kampus menambah 10 jenis fasilitas baru, apakah method `kelolaReservasi` dan loop di `Main.java` perlu diubah?
- Kaitkan dengan konsep **upcasting** (objek turunan ditampung oleh referensi bertipe induk).

---

## Bagian E — `instanceof` dan Downcasting

### 1. Pertanyaan Basic
1. Apa perbedaan **upcasting** dan **downcasting**?
2. Kenapa kita membutuhkan **downcasting**, dan mengapa harus selalu didahului pengecekan `instanceof`?

### 2. Pertanyaan ke Kode (`src/PengelolaReservasi.java`)
1. Di dalam `tampilkanInfoKhusus(FasilitasOlahraga fasilitas)`, kenapa kita tidak bisa langsung memanggil `fasilitas.getRekomendasiSepatu()` atau `fasilitas.getSisaLapanganTersedia()` tanpa melakukan casting `(LapanganFutsal) fasilitas` terlebih dahulu?
2. Apa yang terjadi jika pengecekan `if (fasilitas instanceof LapanganFutsal)` dihapus lalu baris `LapanganFutsal futsal = (LapanganFutsal) fasilitas;` dijalankan saat `fasilitas` ternyata berisi objek `KolamRenang`? Apakah error terjadi saat *compile* atau *runtime*, dan apa nama exception-nya?
3. Pada baris `if (fasilitas instanceof Reservable)` lalu `Reservable reservable = (Reservable) fasilitas;`, kenapa kita juga perlu casting ke `Reservable` untuk memanggil `cekJadwal()`?

### Hint / Tips
- Compiler hanya mengizinkan pemanggilan method yang **terdaftar di tipe referensi** (`FasilitasOlahraga`).
- Nama exception runtime di Java untuk kesalahan casting adalah `ClassCast...`.
