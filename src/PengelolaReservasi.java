/**
 * Class pengelola untuk memproses pemesanan berbagai fasilitas olahraga
 * melalui satu alur polimorfisme.
 */
public class PengelolaReservasi {

    /**
     * Memproses reservasi fasilitas olahraga (sesuai spesifikasi tugas).
     * Memanggil overload lengkap dengan penyewa default (Anggota Kampus).
     */
    public void kelolaReservasi(FasilitasOlahraga fasilitas, int durasi) {
        kelolaReservasi(fasilitas, durasi, "Mahasiswa Kampus", true);
    }

    /**
     * Overload kelolaReservasi dengan tambahan nama penyewa dan status keanggotaan.
     */
    public void kelolaReservasi(FasilitasOlahraga fasilitas, int durasi,
                                String namaPenyewa, boolean anggota) {
        System.out.println("------------------------------------------------------------");

        // 1. Polimorfisme: memanggil method tampilkanInfo() versi masing-masing subclass
        fasilitas.tampilkanInfo();

        // 2. Polimorfisme & Overloading: menghitung biaya reguler dan biaya anggota
        double biayaReguler = fasilitas.hitungBiaya(durasi);
        double biayaAnggota = fasilitas.hitungBiaya(durasi, true);
        double totalBayar   = fasilitas.hitungBiaya(durasi, anggota);

        System.out.println("\n--- Rincian Biaya (" + durasi + " jam) ---");
        System.out.printf("Tarif Reguler  : Rp %,.0f%n", biayaReguler);
        System.out.printf("Tarif Anggota  : Rp %,.0f (Diskon 15%%)%n", biayaAnggota);
        System.out.printf("Total Tagihan  : Rp %,.0f (Status: %s)%n",
                totalBayar, (anggota ? "Anggota Kampus" : "Umum"));

        // 3. instanceof & Downcasting: mengakses atribut/method khusus setiap subclass
        tampilkanInfoKhusus(fasilitas);

        // 4. Interface Reservable: memeriksa jadwal dan membuat reservasi
        System.out.println("\n--- Proses Reservasi ---");
        if (fasilitas instanceof Reservable) {
            Reservable reservable = (Reservable) fasilitas;
            if (reservable.cekJadwal(durasi)) {
                reservable.buatReservasi(namaPenyewa);
            } else {
                System.out.println("[RESERVASI DITOLAK] Jadwal tidak tersedia atau durasi ("
                        + durasi + " jam) melebihi batas ketentuan untuk "
                        + fasilitas.getNamaFasilitas() + ".");
            }
        } else {
            System.out.println("[INFO] Fasilitas ini tidak mendukung reservasi online.");
        }

        System.out.println("------------------------------------------------------------\n");
    }

    /**
     * Mengenali tipe objek aktual menggunakan instanceof, lalu melakukan
     * downcasting secara aman untuk mengakses atribut & method khusus tiap subclass.
     */
    private void tampilkanInfoKhusus(FasilitasOlahraga fasilitas) {
        System.out.println("\n--- Informasi Khusus Fasilitas (Downcasting) ---");

        if (fasilitas instanceof LapanganFutsal) {
            LapanganFutsal futsal = (LapanganFutsal) fasilitas;
            System.out.println("Jenis Permukaan : " + futsal.getJenisLapangan());
            System.out.println("Rekomendasi     : " + futsal.getRekomendasiSepatu());
        } else if (fasilitas instanceof LapanganBadminton) {
            LapanganBadminton badminton = (LapanganBadminton) fasilitas;
            System.out.println("Total Lapangan  : " + badminton.getJumlahLapangan() + " court");
            System.out.println("Sisa Tersedia   : " + badminton.getSisaLapanganTersedia() + " court");
        } else if (fasilitas instanceof KolamRenang) {
            KolamRenang kolam = (KolamRenang) fasilitas;
            System.out.println("Batas Pengunjung: " + kolam.getKapasitasPengunjung() + " orang");
            System.out.println("Keselamatan     : " + kolam.getStandarKeselamatan());
        }
    }
}
