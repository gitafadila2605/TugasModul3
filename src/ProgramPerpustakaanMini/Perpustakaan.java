package ProgramPerpustakaanMini;

import java.util.ArrayList;
import java.util.List;

/**
 * Kelas {@code Perpustakaan} mengelola daftar buku dan proses peminjaman.
 *
 * Kelas ini berfungsi sebagai pengelola utama data buku di sistem.
 * Menyediakan fitur untuk menambah, menampilkan, dan meminjam buku.
 *
 * @author Gita
 * @version 1.0
 */
public class Perpustakaan {
    private List<Buku> daftarBuku = new ArrayList<>();

    /**
     * Menambahkan buku ke dalam daftar perpustakaan.
     *
     * @param buku objek buku yang akan ditambahkan
     */
    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    /**
     * Menampilkan semua buku dalam perpustakaan ke layar.
     */
    public void tampilkanDaftarBuku() {
        System.out.println("=== Daftar Buku ===");
        for (int i = 0; i < daftarBuku.size(); i++) {
            daftarBuku.get(i).tampilkanInfo(i + 1);
        }
    }

    /**
     * Memproses peminjaman buku berdasarkan nomor indeks.
     *
     * @param index indeks buku yang akan dipinjam (dimulai dari 0)
     */
    public void pinjamBuku(int index) {
        if (index < 0 || index >= daftarBuku.size()) {
            System.out.println("Nomor buku tidak valid.");
            return;
        }

        Buku buku = daftarBuku.get(index);
        if (buku.isTersedia()) {
            buku.pinjam();
            System.out.println("Berhasil meminjam buku: " + buku.getJudul());
        } else {
            System.out.println("Maaf, buku sedang dipinjam.");
        }
    }
}
