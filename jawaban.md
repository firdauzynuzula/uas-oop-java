# Kunci Jawaban Uji Lisan — UAS PBO Kelas 2C

Panduan jawaban lengkap untuk seluruh pertanyaan pada `pertanyaan-pertanyaan.md`, dilengkapi poin penting yang disukai dosen penguji saat demo program.

---

## Bagian A — Abstract Class & Overloading

### 1. Jawaban Basic
1. **Apa itu *abstract class* dan kenapa tidak bisa diinstansiasi (`new`)?**
   - *Abstract class* adalah class kerangka (blueprint umum) yang tidak lengkap karena dapat memiliki satu atau lebih *abstract method* (method tanpa isi/body).
   - Objeknya tidak bisa dibuat langsung dengan `new FasilitasOlahraga(...)` karena *abstract class* baru mendefinisikan gambaran umum dan belum punya implementasi lengkap (contohnya rumus `hitungBiaya(int durasi)` belum ditentukan). Objek nyata harus dibuat dari class turunannya yang sudah melengkapi semua *abstract method*.
2. **Perbedaan Overloading dan Overriding:**
   - **Overloading**: Method dengan **nama sama** di class yang sama (atau diwarisi), tetapi **daftar parameternya berbeda** (jumlah, tipe, atau urutan parameter berbeda). Contoh: `hitungBiaya(int durasi)` dan `hitungBiaya(int durasi, boolean anggota)`. Ditentukan saat *compile-time*.
   - **Overriding**: Class turunan **menulis ulang** method dari class induk dengan **nama, parameter, dan return type yang sama persis** (biasanya ditandai `@Override`) untuk memberikan perilaku spesifik. Contoh: `tampilkanInfo()` dan `hitungBiaya(int durasi)` di tiap subclass. Ditentukan saat *runtime* (*dynamic dispatch*).

### 2. Jawaban ke Kode (`src/FasilitasOlahraga.java`)
1. **Kenapa `hitungBiaya(int durasi)` dibuat `abstract`, sedangkan `tampilkanInfo()` dan `hitungBiaya(int durasi, boolean anggota)` dibuat konkret?**
   - `hitungBiaya(int durasi)` dibuat `abstract` karena **rumus biaya dasar setiap fasilitas berbeda** (Futsal memakai biaya perawatan, Badminton memakai biaya operasional per jam, Kolam Renang memakai biaya kebersihan). Dengan `abstract`, compiler memaksa setiap class turunan wajib menuliskan rumusnya sendiri.
   - `tampilkanInfo()` dibuat konkret karena **data umum semua fasilitas sama** (kode, nama, tarif per jam), sehingga bisa dipakai ulang oleh semua subclass lewat `super.tampilkanInfo()`.
   - `hitungBiaya(int durasi, boolean anggota)` dibuat konkret karena **aturan diskon anggota kampus (15%) berlaku seragam untuk semua fasilitas**, jadi cukup ditulis sekali di superclass tanpa perlu diduplikasi di ketiga subclass.
2. **Kenapa `double biayaNormal = hitungBiaya(durasi);` bisa dipanggil padahal `hitungBiaya(durasi)` adalah `abstract`?**
   - Karena `FasilitasOlahraga` tidak pernah bisa dibuat objeknya secara langsung. Setiap kali `hitungBiaya(durasi, anggota)` dijalankan pada saat *runtime*, objek `this` yang menjalankannya **pasti merupakan objek konkret dari salah satu class turunan** (`LapanganFutsal`, `LapanganBadminton`, atau `KolamRenang`) yang sudah wajib mengimplementasikan `hitungBiaya(durasi)`.
   - Melalui mekanisme **dynamic method dispatch (polimorfisme)**, Java otomatis memanggil implementasi `hitungBiaya(durasi)` milik objek aktual tersebut.

---

## Bagian B — Inheritance & Overriding

### 1. Jawaban Basic
1. **Fungsi *inheritance* (`extends`) dan keyword `super`:**
   - **Inheritance (`extends`)** memungkinkan class turunan (subclass) mewarisi atribut dan method dari class induk (superclass), sehingga kode lebih rapi, terstruktur, dan menghindari duplikasi (*code reuse*).
   - **`super`** digunakan di dalam subclass untuk:
     - Memanggil constructor milik superclass (`super(...)`), atau
     - Mengakses method/atribut milik superclass yang sedang di-*override* (`super.tampilkanInfo()`).
2. **Kapan perlu melakukan overriding?**
   - Ketika perilaku default dari class induk **belum cukup atau perlu disesuaikan** dengan kebutuhan spesifik class turunan. Misalnya `tampilkanInfo()` di induk hanya mencetak kode, nama, dan tarif; sedangkan di `LapanganFutsal` perlu ditambah jenis lapangan dan biaya perawatan.

### 2. Jawaban ke Kode (`LapanganFutsal.java`, `LapanganBadminton.java`, `KolamRenang.java`)
1. **Fungsi `super(kodeFasilitas, namaFasilitas, tarifPerJam);` dan dampak jika dihapus:**
   - Fungsinya untuk meneruskan nilai atribut umum ke constructor `FasilitasOlahraga` agar atribut `private` di class induk (`kodeFasilitas`, `namaFasilitas`, `tarifPerJam`) terinisialisasi dengan benar.
   - **Jika dihapus akan terjadi *compile error***, karena Java secara otomatis mencoba memanggil `super()` (constructor tanpa parameter), sedangkan `FasilitasOlahraga` tidak memiliki constructor tanpa parameter.
2. **Kenapa tetap memanggil `super.tampilkanInfo();` di dalam method `tampilkanInfo()` yang di-*override*?**
   - Agar logika pencetakan informasi umum (kode, nama, tarif per jam) **tidak perlu ditulis ulang** di ketiga class turunan. Subclass cukup memanggil `super.tampilkanInfo()` untuk menampilkan bagian umum, lalu menambahkan baris `System.out.println` untuk atribut khususnya masing-masing.

---

## Bagian C — Interface

### 1. Jawaban Basic
1. **Apa itu *interface* dan bedanya dengan *abstract class*?**
   - *Interface* adalah kontrak perilaku yang mendefinisikan *apa yang bisa dilakukan* sebuah class (hubungan *can-do*), berisi daftar method yang harus diimplementasikan oleh class yang menggunakannya.
   - **Perbedaan utama**:
     - *Abstract class* bisa memiliki atribut instance (state), constructor, dan method konkret/abstract; sebuah class di Java hanya bisa `extends` **satu** abstract class (single inheritance).
     - *Interface* tidak memiliki constructor dan tidak menyimpan state instance (hanya konstanta `public static final`); sebuah class bisa `implements` **banyak** interface sekaligus (multiple implementation).
2. **Kewajiban class yang menuliskan `implements Reservable`:**
   - Wajib mengimplementasikan (memberikan body pada) **semua method** yang dideklarasikan di dalam interface `Reservable`, yaitu `public boolean cekJadwal(int durasi)` dan `public void buatReservasi(String namaPenyewa)` (kecuali jika class tersebut juga `abstract`).

### 2. Jawaban ke Kode (`src/Reservable.java` & Class Turunan)
1. **Kenapa `Reservable` diimplementasikan di class turunan dan bukan di `FasilitasOlahraga`?**
   - Sesuai pemisahan tanggung jawab (*separation of concerns*): tidak semua fasilitas olahraga di dunia nyata pasti bisa direservasi. Jika nanti kampus menambahkan `JoggingTrack` atau `TamanFitness` yang bebas dipakai tanpa booking, class tersebut tetap bisa `extends FasilitasOlahraga` tanpa dipaksa mengimplementasikan `Reservable`.
   - Selain itu, cara ini membuat pengecekan `if (fasilitas instanceof Reservable)` di `PengelolaReservasi` benar-benar bermakna secara desain.
2. **Kenapa perilaku `cekJadwal(int durasi)` berbeda antara `LapanganBadminton` dan `KolamRenang`?**
   - Karena setiap class turunan mengimplementasikan kontrak `Reservable` sesuai aturan bisnis masing-masing:
     - **`LapanganBadminton`** memiliki banyak court (`jumlahLapangan = 4`) dan melacak `lapanganTerpakai`. Selama masih ada court tersisa (`getSisaLapanganTersedia() > 0`) dan `durasi` antara `1–3 jam`, reservasi berkali-kali tetap diizinkan hingga semua court penuh.
     - **`KolamRenang`** memakai sistem booking per sesi (`boolean sedangDipesan`) dengan batas maksimal `1–2 jam`. Setelah dipesan sekali (`sedangDipesan = true`), pemesanan berikutnya langsung ditolak karena sesi sudah terpakai (terlebih jika durasi 3 jam melebihi batas maksimal).

---

## Bagian D — Polimorfisme (*Polymorphic Arguments* & *Heterogeneous Collection*)

### 1. Jawaban Basic
1. **Apa itu polimorfisme?**
   - Polimorfisme (*banyak bentuk*) adalah kemampuan satu referensi bertipe induk/interface untuk merujuk ke berbagai objek turunan yang berbeda, dan saat method dipanggil, perilaku yang dijalankan menyesuaikan dengan tipe objek aslinya (*runtime*).
2. **Apa fungsi *polymorphic arguments* dan keuntungannya?**
   - *Polymorphic argument* adalah penggunaan tipe induk (`FasilitasOlahraga`) sebagai tipe parameter pada suatu method sehingga method tersebut dapat menerima objek dari **seluruh class turunannya**.
   - **Keuntungannya**:
     - Cukup menulis **satu method** untuk menangani semua jenis fasilitas (tidak perlu duplikasi kode).
     - **Mudah dikembangkan (scalable)**: jika nanti ada class baru (misalnya `LapanganBasket extends FasilitasOlahraga`), method pengelola langsung bisa menerimanya tanpa perlu diubah.

### 2. Jawaban ke Kode (`src/PengelolaReservasi.java` & `src/Main.java`)
1. **Bagian *polymorphic argument* di `PengelolaReservasi` dan perbandingan tanpa polimorfisme:**
   - Bagian *polymorphic argument*-nya adalah parameter **`FasilitasOlahraga fasilitas`** pada `kelolaReservasi(FasilitasOlahraga fasilitas, int durasi)`.
   - Jika **tanpa polimorfisme**, kita harus membuat **3 method terpisah** (atau 3 overload berbeda): `kelolaReservasi(LapanganFutsal f, int durasi)`, `kelolaReservasi(LapanganBadminton b, int durasi)`, dan `kelolaReservasi(KolamRenang k, int durasi)` dengan isi logika yang hampir sama berulang-ulang.
2. **Kenapa 3 objek berbeda bisa masuk ke `ArrayList<FasilitasOlahraga>` dan diproses dengan satu loop?**
   - Karena terjadi **upcasting otomatis**: `LapanganFutsal`, `LapanganBadminton`, dan `KolamRenang` semuanya adalah turunan (`is-a`) dari `FasilitasOlahraga`, sehingga sah disimpan dalam satu koleksi heterogen bertipe `ArrayList<FasilitasOlahraga>`.
   - Saat dilakukan satu perulangan `for (FasilitasOlahraga fasilitas : daftarFasilitas)`, tiap elemen dikirim ke `pengelola.kelolaReservasi(fasilitas, durasiSewa)`. Di dalamnya, pemanggilan `fasilitas.tampilkanInfo()` dan `fasilitas.hitungBiaya(durasi)` otomatis mengeksekusi implementasi milik masing-masing objek aktual.

---

## Bagian E — `instanceof` dan Downcasting

### 1. Jawaban Basic
1. **Perbedaan Upcasting dan Downcasting:**
   - **Upcasting**: Mengubah referensi dari tipe **subclass ke superclass** (misal `FasilitasOlahraga f = new LapanganFutsal(...)`). Selalu aman dan terjadi secara otomatis (*implisit*).
   - **Downcasting**: Mengubah referensi dari tipe **superclass kembali ke subclass** (misal `LapanganFutsal futsal = (LapanganFutsal) f`). Harus ditulis secara manual (*eksplisit*) dan berisiko error jika tipe aslinya tidak cocok.
2. **Kenapa butuh downcasting dan wajib pakai `instanceof`?**
   - **Butuh downcasting** ketika kita ingin mengakses atribut atau method **khusus** milik subclass yang tidak didefinisikan di superclass (contoh: `getRekomendasiSepatu()`, `getSisaLapanganTersedia()`, `getStandarKeselamatan()`).
   - **Wajib `instanceof`** terlebih dahulu untuk memastikan tipe asli objek di memori memang cocok dengan tipe target casting, agar program tidak crash karena `ClassCastException`.

### 2. Jawaban ke Kode (`src/PengelolaReservasi.java`)
1. **Kenapa tidak bisa langsung memanggil `fasilitas.getRekomendasiSepatu()` tanpa downcasting?**
   - Karena tipe referensi variabel `fasilitas` adalah `FasilitasOlahraga`. Saat *compile-time*, compiler Java hanya memeriksa method yang terdaftar pada `FasilitasOlahraga`. Method `getRekomendasiSepatu()` hanya ada di `LapanganFutsal`, sehingga memanggilnya langsung dari referensi `FasilitasOlahraga` akan menghasilkan **compile error** (*cannot find symbol*).
2. **Apa yang terjadi jika `if (fasilitas instanceof LapanganFutsal)` dihapus lalu objek `KolamRenang` di-cast ke `LapanganFutsal`?**
   - Program **tetap lolos compile** (karena `LapanganFutsal` memang subclass dari `FasilitasOlahraga`), tetapi akan **error saat dijalankan (*runtime error*)**.
   - Nama exception yang muncul adalah **`java.lang.ClassCastException`** (karena `KolamRenang` tidak dapat diubah menjadi `LapanganFutsal`).
3. **Kenapa baris `if (fasilitas instanceof Reservable)` juga perlu casting ke `(Reservable) fasilitas`?**
   - Karena `FasilitasOlahraga` **tidak** mengimplementasikan `Reservable` (yang mengimplementasikannya adalah class-class turunannya). Maka, dari sudut pandang compiler, referensi bertipe `FasilitasOlahraga` tidak memiliki method `cekJadwal()` dan `buatReservasi()`.
   - Oleh karena itu, kita mengecek dulu apakah objek aktual tersebut mengimplementasikan `Reservable` menggunakan `instanceof`, lalu melakukan casting `(Reservable) fasilitas` agar method `cekJadwal()` dan `buatReservasi()` dapat dipanggil dengan aman.

---

## Tips Singkat Saat Menjawab di Depan Dosen Penguji

1. **Sebutkan kata kunci PBO dengan tegas**: *upcasting*, *downcasting*, *dynamic dispatch*, *polymorphic argument*, *heterogeneous collection*, *code reuse*, dan *ClassCastException*.
2. **Bedakan *compile-time* vs *runtime***: Dosen sangat suka jika mahasiswa paham bahwa compiler melihat **tipe referensi** (`FasilitasOlahraga`), sedangkan JVM saat runtime menjalankan **tipe objek aktual** (`LapanganFutsal`, `LapanganBadminton`, `KolamRenang`).
3. **Tunjukkan langsung di kode**: Saat menjawab, arahkan kursor atau sebutkan nama file & method-nya (misalnya *"di `PengelolaReservasi.java` pada method `kelolaReservasi`..."*) untuk membuktikan Anda benar-benar menguasai kode yang Anda buat.
