package Pertemuan14;
import java.util.Scanner;
public class RekapLaundry06 {
    public static String layanan[] = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    public static int harga[] = {6000, 8000, 5000, 12000};
    public static String hari[] = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
    public static int[][] data;
    public static int[] totalP;
    public static int[][] DataBerat() {
        Scanner sc = new Scanner(System.in);
        int inputData[][] = new int[hari.length][layanan.length];

        for (int i = 0; i < hari.length; i++) {
            System.out.println();
            System.out.println(hari[i]);
            for (int j = 0; j < layanan.length; j++) {
                System.out.print(layanan[j] + " (Kg) : ");
                inputData[i][j] = sc.nextInt();
            }
        }
        sc.close();
        return inputData;
    }
    public static int[][] TampilRekap() {
        System.out.println();
        System.out.printf(" %-14s | %-10s |","Layanan", "Harga/Kg");
        
        for (int i = 0; i < data.length; i++) {
            System.out.printf(" %6s |", hari[i]);
        }
        System.out.println();
        
        System.out.println("------------------------------------------------------------------------------------");
        for (int i = 0; i < data[i].length; i++) {
            System.out.printf(" %-14s | %-10s |", layanan[i], ("Rp. " + harga[i]));
            for (int j = 0; j < data.length; j++) {
                System.out.printf(" %6d |", data[j][i]);
            }
            System.out.println();
        }
        return data;
    }
    public static int TotalPerlayanan(int [][] data, int idxLayanan) {
        int totalLayanan = 0;
        for (int i = 0; i < hari.length; i++) {
            totalLayanan += data[i][idxLayanan];
        }
        return totalLayanan;
    }
    public static int[] simpanTotalPL() {
        int[] totalPL = new int[layanan.length];
        for (int i = 0; i < layanan.length; i++) {
            totalPL[i] = TotalPerlayanan(data, i);
        }
        return totalPL;
    }
    public static void tampilTotalPL(int[] totalPL) {
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + " : " + totalPL[i] + " Kg");
        }
    }
    public static String Tertinggi(int[] totalPL){
        int tertinggi = 0;
        String tinggi = "";
        for (int i = 0; i < layanan.length; i++) {
            if (totalPL[i] > tertinggi) {
                tertinggi = totalP[i];
                tinggi = layanan[i];
            }            
        }
        return tinggi;
    }
    public static String Haritersibuk(int[][] data) {
        int[] totalPerhari = new int [hari.length];
        int tertinggi = 0;
        String tersibuk = "";
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                totalPerhari[i] += data[i][j]; 
            }
        }
        for (int i = 0; i < totalPerhari.length; i++) {
            if (totalPerhari[i] > tertinggi) {
                tertinggi = totalPerhari[i];
                tersibuk = hari[i];
            }
        }
        return tersibuk;
    }
    public static void totalPendapatan(int[] totalPL) {
        int[] total = new int[layanan.length];
        int totalSeluruh = 0;
        for (int i = 0; i < totalPL.length; i++) {
            total[i] = harga[i] * totalPL[i];
        }
        for (int i = 0; i < total.length; i++) {
            System.out.println("Total " + layanan[i] + " : Rp. " + total[i]);
        }
        for (int i = 0; i < total.length; i++) {
            totalSeluruh += total[i];
        }
        System.out.println("Total Seluruh Layanan : Rp. " + totalSeluruh);
    }
    public static void main(String[] args) {
        data = DataBerat();
        TampilRekap();
        totalP = simpanTotalPL();
        tampilTotalPL(totalP);
        System.out.println("\nLayanan Tertinggi : " + Tertinggi(totalP));
        System.out.println("\nHari Tersibuk : " + Haritersibuk(data));
        System.out.println();
        totalPendapatan(totalP);
    }
}