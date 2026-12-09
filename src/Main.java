import java.util.ArrayList;

/**
 * Program utama Sistem Pemesanan dan Penyewaan Fasilitas Olahraga Kampus.
 * Mendemonstrasikan Abstract Class, Inheritance, Overriding, Overloading,
 * Interface, Polimorfisme dengan ArrayList, serta instanceof & Downcasting.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("   SISTEM PEMESANAN & PENYEWAAN FASILITAS OLAHRAGA KAMPUS   ");
        System.out.println("============================================================\n");

        // 1. Membuat objek dari tiga class turunan FasilitasOlahraga
        LapanganFutsal futsal = new LapanganFutsal(
                "FTS-01",
                "Lapangan Futsal Indoor A",
                120000,
                "Rumput Sintetis",
                25000
        );

        LapanganBadminton badminton = new LapanganBadminton(
                "BDM-01",
                "GOR Badminton Polinema",
                60000,
                4,
                15000
        );

        KolamRenang kolam = new KolamRenang(
                "KLM-01",
                "Kolam Renang Semi-Olimpik",
                150000,
                30,
                50000
        );

        // 2. Menyimpan seluruh objek ke dalam ArrayList bertipe FasilitasOlahraga
        ArrayList<FasilitasOlahraga> daftarFasilitas = new ArrayList<>();
        daftarFasilitas.add(futsal);
        daftarFasilitas.add(badminton);
        daftarFasilitas.add(kolam);

        // 3. Memproses seluruh fasilitas melalui satu perulangan dan satu alur pengelola
        PengelolaReservasi pengelola = new PengelolaReservasi();
        int durasiSewa = 2; // 2 jam (valid untuk seluruh jenis fasilitas)

        System.out.println(">>> PROSES RESERVASI SEMUA FASILITAS (DURASI: " + durasiSewa + " JAM) <<<\n");
        for (FasilitasOlahraga fasilitas : daftarFasilitas) {
            pengelola.kelolaReservasi(fasilitas, durasiSewa);
        }

        // 4. Uji skenario tambahan:
        //    - Badminton masih memiliki sisa court (berhasil untuk penyewa umum)
        //    - Kolam renang sudah dipesan & durasi 3 jam melebihi batas (ditolak)
        System.out.println(">>> UJI SKENARIO TAMBAHAN (PENYEWA UMUM & VALIDASI JADWAL) <<<\n");
        pengelola.kelolaReservasi(badminton, 3, "Budi Santoso (Umum)", false);
        pengelola.kelolaReservasi(kolam, 3, "Andi Wijaya", true);
    }
}
