package Pertemuan14;
import java.util.Scanner;
public class Kafe_06 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        // if (jamKunjung >=14 && jamKunjung <= 16) {
        //     System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        // }

        System.out.println(" ===== MENU RESTO KAFE ===== ");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    public static int hitungTotalHarga06(int[] pilihanMenu, int[] banyakItem, int jumlahPesanan) {
        int[] hargaItem = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal=0;
        for (int i = 0; i < jumlahPesanan; i++) {
            hargaTotal += hargaItem[pilihanMenu[i]-1] * banyakItem[i];
        }
            return hargaTotal;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int afterDiskon = total;
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            if (isMember) {
                afterDiskon = total - (total*60/100);
            } else
                afterDiskon = total - (total*50/100);
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            if (isMember) {
                afterDiskon = total - (total*40/100);
            } else
                afterDiskon = total - (total*30/100);
        }
        return afterDiskon;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nama Pelanggan : ");
        String nama = sc.nextLine();
        System.out.print("Apakah Member (y/t) : ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("Jam Kunjung (0-23) : ");
        int jamKunjung = sc.nextInt();
        
        Menu (nama, isMember, jamKunjung);

        String tambah;
        int i=0;
        int pilihanMenu[] = new int[100];
        int banyakItem[] = new int[100];
        do {
            do {
                System.out.print("Masukkan nomor menu yang ingin Anda pesan: ");
                pilihanMenu[i] = sc.nextInt();
                if (pilihanMenu[i]<1 || pilihanMenu[i]>6) {
                    System.out.println("Menu Tidak Tersedia");
                }
            } while (pilihanMenu[i]<1 || pilihanMenu[i]>6);
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            banyakItem[i] = sc.nextInt();
            sc.nextLine();
            i++;
            System.out.print("Tambah Menu? (y/t) : ");
            tambah = sc.nextLine();
        } while (tambah.equalsIgnoreCase("y"));

        
        int totalBayar = hitungTotalHarga06(pilihanMenu, banyakItem, i);
        System.out.print("Masukkan Kode Promo : ");
        String KPromo = sc.nextLine();
        int afterDiskon = hitungDiskon(totalBayar, KPromo, isMember);
        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
        System.out.println("========================================");
        System.out.println("Total bayar untuk pesanan Anda: Rp" + afterDiskon);
        sc.close();
    }
}