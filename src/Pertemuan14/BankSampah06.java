package Pertemuan14;
import java.util.Scanner;

public class BankSampah06 {
    public static double[] InputSetoran(int n) {
        Scanner sc = new Scanner(System.in);
        double berat[] = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Input Berat Nasabah Ke-" + (i+1) + " (Kg) : ");
            berat[i] = sc.nextDouble();
        }
        sc.close();
        return berat;  
    }
    public static void TampilSetoran(double berat[]) {
        System.out.println("========= Daftar Setoran ========");
        for (int i = 0; i < berat.length; i++) {
            System.out.println("Nasabah Ke-"+ (i+1) + " : " + berat[i] + " Kg");
        }
    }
    public static double TotalSetoran(double berat[]) {
        double total = 0;
        for (int i = 0; i < berat.length; i++) {
            total += berat[i];
        }
        return total;
    }
    public static void HitungSaldo(double berat[]) {
        System.out.println("========= Saldo Nasabah =========");
        for (int i = 0; i < berat.length; i++) {
            System.out.println("Saldo Nasabah Ke-"+ (i+1) + " : Rp " + (3000 * berat[i]));
        }
    }
    public static void NasabahTerbanyak (double berat[]) {
        double Terbanyak = 0;
        int p = 0;
        System.out.println("======= Nasabah Terbanyak =======");
        for (int i = 0; i < berat.length; i++) {
            if (berat[i] > Terbanyak) {
                Terbanyak = berat[i];
                p++;
            }
        }
        System.out.println("Nasabah Terbanyak : Nasabah Ke-" + p);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input Jumlah Nasabah : ");
        int n = sc.nextInt();
        double berat[] = new double[n];
        berat = InputSetoran(n);
        TampilSetoran(berat);
        System.out.println("Total Berat : " + TotalSetoran(berat) + " Kg");
        HitungSaldo(berat);
        NasabahTerbanyak(berat);
        sc.close();
    }
}
