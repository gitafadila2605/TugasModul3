package ProgramPerpustakaanMini;

/**
 * Kelas {@code Buku} merepresentasikan data sebuah buku di perpustakaan,
 * termasuk judul dan status ketersediaannya.
 *
 * @author Gita
 * @version 1.0
 */
public class Buku {
    private String judul;
    private boolean tersedia;

    /**
     * Konstruktor untuk membuat objek buku baru.
     *
     * @param judul judul buku
     * @param tersedia status ketersediaan buku
     */
    public Buku(String judul, boolean tersedia) {
        this.judul = judul;
        this.tersedia = tersedia;
    }

    /**
     * Mengambil judul buku.
     *
     * @return judul buku
     */
    public String getJudul() {
        return judul;
    }

    /**
     * Mengecek apakah buku tersedia untuk dipinjam.
     *
     * @return true jika tersedia, false jika sedang dipinjam
     */
    public boolean isTersedia() {
        return tersedia;
    }

    /**
     * Mengubah status buku menjadi sedang dipinjam.
     */
    public void pinjam() {
        tersedia = false;
    }

    /**
     * Mengubah status buku menjadi tersedia kembali.
     */
    public void kembalikan() {
        tersedia = true;
    }

    /**
     * Menampilkan informasi buku ke layar.
     *
     * @param nomor nomor urut buku dalam daftar
     */
    public void tampilkanInfo(int nomor) {
        System.out.println(nomor + ". " + judul + " - " + (tersedia ? "Tersedia" : "Dipinjam"));
    }
}
