package Pertemuan15;
import java.util.Scanner;

public class Pegawai_06 {
    public static void RekapPegawai(String[] nama, int[][] jamKerja) {
        int terbanyak = 0;
        int total = 0;
        String status = "";
        System.out.println("------ Rekap Pegawai ------");
        for (int i = 0; i < jamKerja.length; i++) {
            System.out.println("Nama Pegawai : " + nama[i]);
            for (int j = 0; j < jamKerja[i].length; j++) {
                if (jamKerja[i][j] > terbanyak) {
                    terbanyak = jamKerja[i][j];
                }
                total += jamKerja[i][j];
                if (total > 40) {
                    status = "LEMBUR";
                } else {
                    status = "TIDAK LEMBUR";
                }
            }
            System.out.println("Total : " + total);
            System.out.println("Jam Kerja Terbanyak : " + terbanyak);
            System.out.println("Status : " + status);
            System.out.println();
            terbanyak = 0;
            total = 0;
        }
    }
    public static void totalPerhari (int[][] jamKerja) {
        int[] totalPH = new int[5];
        int tertinggi = 0;
        int hari = 0;
        for (int i = 0; i < totalPH.length; i++) {
            for (int j = 0; j < jamKerja.length; j++) {
                totalPH[i] += jamKerja[j][i];
            }
            System.out.println("Total Hari " + (i+1) + " : " + totalPH[i]);
        }
        System.out.println();
        for (int i = 0; i < totalPH.length; i++) {
            if (totalPH[i] > tertinggi) {
                tertinggi = totalPH[i];
                hari = i;
            }
        }
        System.out.println("Hari tertinggi : Hari " + (hari + 1));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input Jumlah Pegawai : ");
        int jmlhPagawai = sc.nextInt();

        String[] nama = new String[jmlhPagawai];        
        int[][] jamKerja = new int[nama.length][5];

        for (int i = 0; i < jamKerja.length; i++) {
            sc.nextLine();
            System.out.print("Input Nama Ke-" + (i+1) + " : ");
            nama[i] = sc.nextLine();
            for (int j = 0; j < jamKerja[i].length; j++) {
                System.out.print("Input Jam Kerja Hari " + (j+1) + " : ");
                jamKerja[i][j] = sc.nextInt();
                if (jamKerja[i][j] <0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak Valid, Ulangi!");
                    j--;
                }
            }
            System.out.println();      
        }
        System.out.println();
        RekapPegawai(nama, jamKerja);
        totalPerhari(jamKerja);
        sc.close();
    }
}
