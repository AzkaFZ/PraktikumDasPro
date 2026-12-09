package Pertemuan14;

public class PengunjungKafe06 {
    public static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja Nomor " + nomorMeja + " - Daftar Nama Pengunjung");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total +=h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");
        // String[] tamu = {"Ali", "Budi", "Citra"};
        // daftarPengunjung(tamu);
        System.out.println("Total 1 Barang : Rp" + hitungTotalBelanja(15000));
        System.out.println("Total 3 Barang : Rp" + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("Total 5 Barang : Rp" + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}
