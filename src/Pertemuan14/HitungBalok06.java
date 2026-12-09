package Pertemuan14;
import java.util.Scanner;

public class HitungBalok06 {
    public static int HitungLuas (int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }
    public static int HitungVolume (int tinggi, int a, int b) {
        int Volume = HitungLuas(a, b) * tinggi;
    return Volume;
    }
    public static int HitungLuasPermukaan(int p, int l, int t) {
        int luasPermukaan = 2 * (HitungLuas(p, l) + HitungLuas(p, t) + HitungLuas(l, t));
        return luasPermukaan;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p, l, t, L, vol, luasPermukaan;
 
        for (int i = 0; i < 3; i++) {
            System.out.println("=== Balok Ke-" + (i+1) + " ===");
            System.out.print("Masukkan panjang : ");
            p = sc.nextInt();
            System.out.print("Masukkan lebar : ");
            l = sc.nextInt();
            System.out.print("Masukkan tinggi : ");
            t = sc.nextInt();
            
            L = HitungLuas(p, l);
            System.out.println("Luas Persegi Panjang adalah " + L);
            vol = HitungVolume (p, l, t);
            System.out.println("Volume Balok Adalah " + vol);
            luasPermukaan = HitungLuasPermukaan(p, l, t);
            System.out.println("luas Permukaan Balok Adalah " + luasPermukaan);


        }
        // L = p * l;
        // System.out.println("Luas persegi panjang adalah " + L);
        // vol = p * l * t;
        // System.out.println("Volume balok adalah " + vol);
        sc.close();
    }
}