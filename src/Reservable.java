/**
 * Interface Reservable mendefinisikan kontrak perilaku reservasi
 * yang wajib diimplementasikan oleh setiap jenis fasilitas olahraga.
 */
public interface Reservable {

    /**
     * Memeriksa apakah jadwal dan durasi sewa memenuhi aturan fasilitas.
     * Mengembalikan true jika jadwal tersedia dan durasi valid, false jika tidak.
     */
    boolean cekJadwal(int durasi);

    /**
     * Membuat reservasi fasilitas atas nama penyewa tertentu.
     */
    void buatReservasi(String namaPenyewa);
}
