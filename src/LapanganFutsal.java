/**
 * Class turunan untuk fasilitas Lapangan Futsal.
 * Meng-extend FasilitasOlahraga dan mengimplementasikan interface Reservable.
 */
public class LapanganFutsal extends FasilitasOlahraga implements Reservable {
    private String jenisLapangan;   // Contoh: Rumput Sintetis, Vinyl, Interlock
    private double biayaPerawatan;  // Biaya perawatan permukaan lapangan per reservasi
    private boolean sedangDipesan;

    // Batas maksimal durasi sewa lapangan futsal per sesi (4 jam)
    private static final int MAKS_DURASI_JAM = 4;

    public LapanganFutsal(String kodeFasilitas, String namaFasilitas, double tarifPerJam, String jenisLapangan, double biayaPerawatan) {
        super(kodeFasilitas, namaFasilitas, tarifPerJam);
        this.jenisLapangan = jenisLapangan;
        this.biayaPerawatan = biayaPerawatan;
        this.sedangDipesan = false;
    }

    public String getJenisLapangan() {
        return jenisLapangan;
    }

    public double getBiayaPerawatan() {
        return biayaPerawatan;
    }

    public boolean isSedangDipesan() {
        return sedangDipesan;
    }

    /**
     * Method khusus milik LapanganFutsal (diakses setelah downcasting).
     */
    public String getRekomendasiSepatu() {
        if (jenisLapangan.equalsIgnoreCase("Rumput Sintetis")) {
            return "Disarankan menggunakan sepatu futsal tipe Turf (TF).";
        }
        return "Disarankan menggunakan sepatu futsal tipe Indoor/Flat (IC).";
    }

    /**
     * Implementasi abstract method hitungBiaya.
     * Rumus: (tarifPerJam * durasi) + biayaPerawatan
     */
    @Override
    public double hitungBiaya(int durasi) {
        return (getTarifPerJam() * durasi) + biayaPerawatan;
    }

    /**
     * Overriding method tampilkanInfo untuk menampilkan informasi khusus Lapangan Futsal.
     */
    @Override
    public void tampilkanInfo() {
        System.out.println("=== [LAPANGAN FUTSAL] ===");
        super.tampilkanInfo();
        System.out.println("Jenis Lapangan : " + jenisLapangan);
        System.out.printf("Biaya Perawatan: Rp %,.0f (per sesi)%n", biayaPerawatan);
        System.out.println("Status         : " + (sedangDipesan ? "Sudah Dipesan" : "Tersedia"));
    }

    /**
     * Aturan jadwal Lapangan Futsal: durasi 1-4 jam dan lapangan belum dipesan.
     */
    @Override
    public boolean cekJadwal(int durasi) {
        return !sedangDipesan && durasi >= 1 && durasi <= MAKS_DURASI_JAM;
    }

    /**
     * Proses reservasi Lapangan Futsal.
     */
    @Override
    public void buatReservasi(String namaPenyewa) {
        this.sedangDipesan = true;
        System.out.println("[RESERVASI BERHASIL] Lapangan Futsal '" + getNamaFasilitas()
                + "' (" + jenisLapangan + ") telah dipesan atas nama: " + namaPenyewa + ".");
    }
}
