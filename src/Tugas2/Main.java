package Tugas2;

/**
 * Kelas Main digunakan sebagai titik masuk (entry point) untuk menjalankan program pendaftaran pasien.
 * Program ini membuat objek {@link PendaftaranPasien} dan menampilkan data pasien serta total biaya.
 * @author Vira
 * @version 1.0
 */
public class Main {

    /**
     * Metode utama yang dijalankan saat program dimulai.
     * Membuat objek pasien dengan data default dan menampilkan informasi pasien.
     *
     * @param args argumen baris perintah (tidak digunakan dalam program ini)
     *
     */
    // Introduce Constant
    public static void main(String[] args) {
        PendaftaranPasien pasien = new PendaftaranPasien("Harvi", "dr. Andi", PendaftaranPasien.BIAYA_DOKTER_DEFAULT, PendaftaranPasien.BIAYA_ADMIN_DEFAULT);
        pasien.printDataPasien();


    }

}
