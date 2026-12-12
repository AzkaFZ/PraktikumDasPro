package Pertemuan15;
import java.util.Scanner;

public class Internet06 {
    public static double HitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }
    public static String TentukanStatus(double rataRata) {
        String status = "";
        if (rataRata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double [5];
        int jumlahGagal = 0;
        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji Ke- " + (i+1) + " (Mbps) : ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        double rataRata = HitungRataRata(hasilUji, jumlahGagal);
        System.out.println("Rata-Rata : " + rataRata);
        System.out.println("Status : " + TentukanStatus(rataRata));
        sc.close();
    }
}