package Pertemuan14;
import java.util.Scanner;

public class KubusLimas06 {
    public static int HitungLuasPersegi(int s) {
        int luasP = s * s;
        return luasP;
    }
    public static int HitungVolumeKubus(int s) {
        int VolumeK = HitungLuasPersegi(s) * s;
        return VolumeK;
    }
    public static int HitungLuasPermukaanKubus(int s) {
        int luasPK = 6 * HitungLuasPersegi(s);
        return luasPK;
    }
    public static double HitungVolumeLimasPersegi(int s, int t) {
        double VolumeLP = (double) HitungLuasPersegi(s) * t / 3;
        return VolumeLP;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int pilihan;

        do {
            System.out.println("============= Menu =============");
            System.out.println("1. Hitung Luas Persegi");
            System.out.println("2. Hitung Volume Kubus");
            System.out.println("3. Hitung Luas Permukaan Kubus");
            System.out.println("4. Hitung Volume Limas Persegi");

            System.out.print("Input Menu (0 = Selesai) : ");
            pilihan = sc.nextInt();

            if (pilihan == 1) {
                System.out.print("Input Sisi : ");
                int s = sc.nextInt();
                System.out.println("Luas Persegi : " + HitungLuasPersegi(s));
            } else if (pilihan == 2) {
                System.out.print("Input Sisi : ");
                int s = sc.nextInt();
                System.out.println("Volume Kubus : " + HitungVolumeKubus(s));
            } else if (pilihan == 3) {
                System.out.print("Input Sisi : ");
                int s = sc.nextInt();
                System.out.println("Luas Permukaan Kubus : " + HitungLuasPermukaanKubus(s));
            } else if (pilihan == 4) {
                System.out.print("Input Sisi : ");
                int s = sc.nextInt();
                System.out.print("Input Tinggi : ");
                int t = sc.nextInt();
                System.out.println("Volume Limas Persegi : " + HitungVolumeLimasPersegi(s, t));                
            } else if (pilihan > 4 || pilihan < 0) {
                System.out.println("Menu Tidak Valid");
            }
            
        } while (pilihan !=0);

        // System.out.print("Input Sisi : ");
        // int s = sc.nextInt();
        // System.out.print("Input Tinggi : ");
        // int t = sc.nextInt();

        // int luasP = HitungLuasPersegi(s);
        // System.out.println("Luas Persegi = " + luasP);
        // int VolumeK = HitungVolumeKubus(s);
        // System.out.println("Volume Kubus = " + VolumeK);
        // int luasPK = HitungLuasPermukaanKubus(s);
        // System.out.println("Luas Permukaan Kubus = " + luasPK);
        // double VolumeLP = HitungVolumeLimasPersegi(s, t);
        // System.out.println("Volume Limas Persegi = " + VolumeLP);
        sc.close();
    }
}
