/**
 * Class turunan untuk fasilitas Lapangan Badminton.
 * Meng-extend FasilitasOlahraga dan mengimplementasikan interface Reservable.
 */
public class LapanganBadminton extends FasilitasOlahraga implements Reservable {
    private int jumlahLapangan;      // Total court badminton yang tersedia di gedung
    private double biayaOperasional; // Biaya listrik/penerangan per jam
    private int lapanganTerpakai;

    // Batas maksimal durasi sewa lapangan badminton per sesi (3 jam)
    private static final int MAKS_DURASI_JAM = 3;

    public LapanganBadminton(String kodeFasilitas, String namaFasilitas, double tarifPerJam,int jumlahLapangan, double biayaOperasional) {
        super(kodeFasilitas, namaFasilitas, tarifPerJam);
        this.jumlahLapangan = jumlahLapangan;
        this.biayaOperasional = biayaOperasional;
        this.lapanganTerpakai = 0;
    }

    public int getJumlahLapangan() {
        return jumlahLapangan;
    }

    public double getBiayaOperasional() {
        return biayaOperasional;
    }

    /**
     * Method khusus milik LapanganBadminton (diakses setelah downcasting).
     */
    public int getSisaLapanganTersedia() {
        return jumlahLapangan - lapanganTerpakai;
    }

    /**
     * Implementasi abstract method hitungBiaya.
     * Rumus: (tarifPerJam * durasi) + (biayaOperasional * durasi)
     * Biaya operasional (lampu/sirkulasi udara) dihitung sesuai lama sewa.
     */
    @Override
    public double hitungBiaya(int durasi) {
        return (getTarifPerJam() * durasi) + (biayaOperasional * durasi);
    }

    /**
     * Overriding method tampilkanInfo untuk menampilkan informasi khusus Lapangan Badminton.
     */
    @Override
    public void tampilkanInfo() {
        System.out.println("=== [LAPANGAN BADMINTON] ===");
        super.tampilkanInfo();
        System.out.println("Jumlah Court   : " + jumlahLapangan + " lapangan ("
                + getSisaLapanganTersedia() + " tersedia)");
        System.out.printf("Biaya Operasional: Rp %,.0f / jam%n", biayaOperasional);
    }

    /**
     * Aturan jadwal Lapangan Badminton: durasi 1-3 jam dan masih ada court yang kosong.
     */
    @Override
    public boolean cekJadwal(int durasi) {
        return getSisaLapanganTersedia() > 0 && durasi >= 1 && durasi <= MAKS_DURASI_JAM;
    }

    /**
     * Proses reservasi Lapangan Badminton (mengurangi jumlah court tersedia).
     */
    @Override
    public void buatReservasi(String namaPenyewa) {
        this.lapanganTerpakai++;
        System.out.println("[RESERVASI BERHASIL] 1 Court di '" + getNamaFasilitas()
                + "' telah dipesan atas nama: " + namaPenyewa
                + ". (Sisa court tersedia: " + getSisaLapanganTersedia() + "/" + jumlahLapangan + ")");
    }
}
