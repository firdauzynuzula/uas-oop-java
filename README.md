# Sistem Pemesanan dan Penyewaan Fasilitas Olahraga Kampus (UAS PBO Kelas 2C)

## Struktur Project

```text
praktikum-minggu-ke-16/
├── src/
│   ├── Reservable.java
│   ├── FasilitasOlahraga.java
│   ├── LapanganFutsal.java
│   ├── LapanganBadminton.java
│   ├── KolamRenang.java
│   ├── PengelolaReservasi.java
│   └── Main.java
├── bin/
└── README.md
```

## Diagram Sederhana Hubungan Class, Inheritance, dan Interface

```mermaid
classDiagram
    class Reservable {
        <<interface>>
        +cekJadwal(durasi: int) boolean
        +buatReservasi(namaPenyewa: String) void
    }

    class FasilitasOlahraga {
        <<abstract>>
        -kodeFasilitas: String
        -namaFasilitas: String
        -tarifPerJam: double
        #DISKON_ANGGOTA: double
        +tampilkanInfo() void
        +hitungBiaya(durasi: int)* double
        +hitungBiaya(durasi: int, anggota: boolean) double
    }

    class LapanganFutsal {
        -jenisLapangan: String
        -biayaPerawatan: double
        -sedangDipesan: boolean
        +getRekomendasiSepatu() String
        +hitungBiaya(durasi: int) double
        +tampilkanInfo() void
        +cekJadwal(durasi: int) boolean
        +buatReservasi(namaPenyewa: String) void
    }

    class LapanganBadminton {
        -jumlahLapangan: int
        -biayaOperasional: double
        -lapanganTerpakai: int
        +getSisaLapanganTersedia() int
        +hitungBiaya(durasi: int) double
        +tampilkanInfo() void
        +cekJadwal(durasi: int) boolean
        +buatReservasi(namaPenyewa: String) void
    }

    class KolamRenang {
        -kapasitasPengunjung: int
        -biayaKebersihan: double
        -sedangDipesan: boolean
        +getStandarKeselamatan() String
        +hitungBiaya(durasi: int) double
        +tampilkanInfo() void
        +cekJadwal(durasi: int) boolean
        +buatReservasi(namaPenyewa: String) void
    }

    class PengelolaReservasi {
        +kelolaReservasi(fasilitas: FasilitasOlahraga, durasi: int) void
        +kelolaReservasi(fasilitas: FasilitasOlahraga, durasi: int, namaPenyewa: String, anggota: boolean) void
        -tampilkanInfoKhusus(fasilitas: FasilitasOlahraga) void
    }

    class Main {
        +main(args: String[]) void
    }

    FasilitasOlahraga <|-- LapanganFutsal : extends
    FasilitasOlahraga <|-- LapanganBadminton : extends
    FasilitasOlahraga <|-- KolamRenang : extends

    Reservable <|.. LapanganFutsal : implements
    Reservable <|.. LapanganBadminton : implements
    Reservable <|.. KolamRenang : implements

    PengelolaReservasi ..> FasilitasOlahraga : uses
    PengelolaReservasi ..> Reservable : uses
    Main ..> PengelolaReservasi : uses
    Main ..> FasilitasOlahraga : stores in ArrayList
```

## Aturan Bisnis & Rumus Biaya

| Fasilitas | Rumus Biaya Reguler | Tarif Anggota | Aturan Jadwal (`cekJadwal`) |
| :--- | :--- | :--- | :--- |
| **Lapangan Futsal** | `(tarifPerJam * durasi) + biayaPerawatan` | Diskon 15% | Durasi `1–4 jam` dan lapangan belum dipesan |
| **Lapangan Badminton** | `(tarifPerJam * durasi) + (biayaOperasional * durasi)` | Diskon 15% | Durasi `1–3 jam` dan masih ada court kosong (`sisa > 0`) |
| **Kolam Renang** | `(tarifPerJam * durasi) + biayaKebersihan` | Diskon 15% | Durasi `1–2 jam` dan sesi belum dipesan |

## Cara Kompilasi dan Menjalankan

```powershell
javac -encoding UTF-8 -d bin src\*.java
java -cp bin Main
```
