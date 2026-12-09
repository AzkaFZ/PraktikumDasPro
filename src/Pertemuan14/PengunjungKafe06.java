package Pertemuan14;

public class PengunjungKafe06 {
    public static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja Nomor " + nomorMeja + " - Daftar Nama Pengunjung");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");
        // String[] tamu = {"Ali", "Budi", "Citra"};
        // daftarPengunjung(tamu);
    }
}
