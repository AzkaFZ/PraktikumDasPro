package Pertemuan14;
import java.util.Scanner;

public class KubusLimas06 {
    public static int HitungLuasPersegi(int s) {
        int luasP = s * s;
        return luasP;
    }
    public static int HitungVolumeKubus(int s) {
        int VolumeK = s * s * s;
        return VolumeK;
    }
    public static int HitungLuasPermukaanKubus(int s) {
        int luasPK = 2 * ((HitungLuasPersegi(s)) + (HitungLuasPersegi(s)) + (HitungLuasPersegi(s)));
        return luasPK;
    }
    public static double HitungVolumeLimasPersegi(int s, int t) {
        double VolumeLP = (double) HitungLuasPersegi(s) * t / 3;
        return VolumeLP;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Input Sisi : ");
        int s = sc.nextInt();
        System.out.print("Input Tinggi : ");
        int t = sc.nextInt();

        int luasP = HitungLuasPersegi(s);
        System.out.println("Luas Persegi = " + luasP);
        int VolumeK = HitungVolumeKubus(s);
        System.out.println("Volume Kubus = " + VolumeK);
        int luasPK = HitungLuasPermukaanKubus(s);
        System.out.println("Luas Permukaan Kubus = " + luasPK);
        double VolumeLP = HitungVolumeLimasPersegi(s, t);
        System.out.println("Volume Limas Persegi = " + VolumeLP);
        sc.close();
    }
}
