/**
 * Abstract class FasilitasOlahraga sebagai induk (superclass) dari seluruh
 * fasilitas olahraga di pusat olahraga kampus.
 */
public abstract class FasilitasOlahraga {
    private String kodeFasilitas;
    private String namaFasilitas;
    private double tarifPerJam;

    // Konstanta diskon khusus anggota kampus (15%)
    protected static final double DISKON_ANGGOTA = 0.15;

    /**
     * Constructor untuk menginisialisasi data umum fasilitas olahraga.
     */
    public FasilitasOlahraga(String kodeFasilitas, String namaFasilitas, double tarifPerJam) {
        this.kodeFasilitas = kodeFasilitas;
        this.namaFasilitas = namaFasilitas;
        this.tarifPerJam = tarifPerJam;
    }

    // Getter untuk menjaga enkapsulasi atribut
    public String getKodeFasilitas() {
        return kodeFasilitas;
    }

    public String getNamaFasilitas() {
        return namaFasilitas;
    }

    public double getTarifPerJam() {
        return tarifPerJam;
    }

    /**
     * Method konkret untuk menampilkan informasi umum fasilitas.
     * Method ini akan di-override oleh setiap class turunan.
     */
    public void tampilkanInfo() {
        System.out.println("Kode Fasilitas : " + kodeFasilitas);
        System.out.println("Nama Fasilitas : " + namaFasilitas);
        System.out.printf("Tarif per Jam  : Rp %,.0f%n", tarifPerJam);
    }

    /**
     * Abstract method untuk menghitung total biaya sewa berdasarkan durasi.
     * Wajib diimplementasikan oleh setiap class turunan dengan rumus masing-masing.
     */
    public abstract double hitungBiaya(int durasi);

    /**
     * Method overloading dari hitungBiaya dengan tambahan parameter status anggota.
     * Anggota kampus mendapatkan potongan harga sebesar 15% dari total biaya reguler.
     */
    public double hitungBiaya(int durasi, boolean anggota) {
        double biayaNormal = hitungBiaya(durasi);
        if (anggota) {
            return biayaNormal * (1.0 - DISKON_ANGGOTA);
        }
        return biayaNormal;
    }
}
