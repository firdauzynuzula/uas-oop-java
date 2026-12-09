/**
 * Class turunan untuk fasilitas Kolam Renang.
 * Meng-extend FasilitasOlahraga dan mengimplementasikan interface Reservable.
 */
public class KolamRenang extends FasilitasOlahraga implements Reservable {
    private int kapasitasPengunjung; // Batas maksimal pengunjung per sesi
    private double biayaKebersihan;  // Biaya kebersihan dan perawatan air per sesi
    private boolean sedangDipesan;

    // Batas maksimal durasi penggunaan kolam renang per sesi (2 jam)
    private static final int MAKS_DURASI_JAM = 2;

    public KolamRenang(String kodeFasilitas, String namaFasilitas, double tarifPerJam, int kapasitasPengunjung, double biayaKebersihan) {
        super(kodeFasilitas, namaFasilitas, tarifPerJam);
        this.kapasitasPengunjung = kapasitasPengunjung;
        this.biayaKebersihan = biayaKebersihan;
        this.sedangDipesan = false;
    }

    public int getKapasitasPengunjung() {
        return kapasitasPengunjung;
    }

    public double getBiayaKebersihan() {
        return biayaKebersihan;
    }

    /**
     * Method khusus milik KolamRenang (diakses setelah downcasting).
     */
    public String getStandarKeselamatan() {
        return "Wajib pakaian renang standar, pengawasan lifeguard aktif, maks. "
                + kapasitasPengunjung + " orang/sesi.";
    }

    /**
     * Implementasi abstract method hitungBiaya.
     * Rumus: (tarifPerJam * durasi) + biayaKebersihan
     */
    @Override
    public double hitungBiaya(int durasi) {
        return (getTarifPerJam() * durasi) + biayaKebersihan;
    }

    /**
     * Overriding method tampilkanInfo untuk menampilkan informasi khusus Kolam Renang.
     */
    @Override
    public void tampilkanInfo() {
        System.out.println("=== [KOLAM RENANG] ===");
        super.tampilkanInfo();
        System.out.println("Kapasitas Maks : " + kapasitasPengunjung + " pengunjung");
        System.out.printf("Biaya Kebersihan: Rp %,.0f (per sesi)%n", biayaKebersihan);
        System.out.println("Status         : " + (sedangDipesan ? "Sesi Penuh/Dipesan" : "Tersedia"));
    }

    /**
     * Aturan jadwal Kolam Renang: durasi 1-2 jam dan sesi belum dipesan.
     */
    @Override
    public boolean cekJadwal(int durasi) {
        return !sedangDipesan && durasi >= 1 && durasi <= MAKS_DURASI_JAM;
    }

    /**
     * Proses reservasi Kolam Renang.
     */
    @Override
    public void buatReservasi(String namaPenyewa) {
        this.sedangDipesan = true;
        System.out.println("[RESERVASI BERHASIL] Sesi Kolam Renang '" + getNamaFasilitas()
                + "' telah dipesan atas nama: " + namaPenyewa
                + " (Maks. " + kapasitasPengunjung + " pengunjung).");
    }
}
