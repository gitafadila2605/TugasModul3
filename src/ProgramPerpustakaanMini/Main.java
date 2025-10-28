package ProgramPerpustakaanMini;

import java.util.Scanner;

/**
 * Kelas utama untuk menjalankan program perpustakaan mini.
 *
 * Program ini menampilkan daftar buku, meminta p engguna memilih buku,
 * lalu memproses peminjaman berdasarkan input pengguna.
 *
 * @author Gita
 * @version 1.0
 */
public class Main {
    /**
     * Method utama (main method) yang menjalankan seluruh program.
     *
     * @param args argumen baris perintah (tidak digunakan di sini)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Perpustakaan perpustakaan = new Perpustakaan();

        // Tambah data buku
        perpustakaan.tambahBuku(new Buku("Pemrograman Java", true));
        perpustakaan.tambahBuku(new Buku("Struktur Data", true));
        perpustakaan.tambahBuku(new Buku("Jaringan Komputer", false));

        System.out.println("=== Program Perpustakaan Mini ===");
        perpustakaan.tampilkanDaftarBuku();

        System.out.print("Pilih nomor buku yang ingin dipinjam: ");
        int pilihan = input.nextInt();
        perpustakaan.pinjamBuku(pilihan - 1);
    }
}
