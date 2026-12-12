package Pertemuan15;
import java.util.Scanner;

public class NilaiMhs06 {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double na = 0.0;
        na = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
        return na;
    }
    public static String tentukanStatus(double na) {
        String status = " ";
        if (na > 50) {
            status = "LULUS";
        } else
            status = "TIDAK LULUS";
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double kuis, uts, uas;
        double[] tugas = new double[5];
        double totalTugas=0, rataTugas, na;
        int jumlahMhs=0, jumlahLulus=0, jumlahTdkLulus=0;
        char tambah;
        String nama, status;

        do {
            System.out.print("Input Nama : ");
            nama = sc.nextLine();
            jumlahMhs++;
            do {
                System.out.println("=================");
                System.out.print("Input Kuis : ");
                kuis = sc.nextInt();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("> Nilai Tidak Valid");
                }
            } while(kuis < 0 || kuis > 100);
            
            do {
                System.out.println("=================");
                System.out.print("Input UTS : ");
                uts = sc.nextInt();

                if (uts < 0 || uts > 100) {
                    System.out.println("> Nilai Tidak Valid");
                }
            } while(uts < 0 || uts > 100);

            do {
                System.out.println("=================");
                System.out.print("Input UAS : ");
                uas = sc.nextInt();

                if (uas < 0 || uas > 100) {
                    System.out.println("> Nilai Tidak Valid");
                }
            } while(uas < 0 || uas > 100);
            
            totalTugas=0;

            for (int j = 0; j < tugas.length; j++) {
                do {
                    System.out.println("======================");
                    System.out.print("Input Tugas ke-" + (j+1) + " : ");
                    tugas[j] = sc.nextDouble();
                    if (tugas[j] < 0 || tugas[j] > 100) {
                        System.out.println("> Nilai Tidak Valid");
                    }
                } while (tugas[j] < 0 || tugas[j] > 100);
                totalTugas += tugas[j];
            }
            rataTugas = totalTugas/tugas.length;
            System.out.println("Rata-rata Tugas : " + rataTugas);
            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            System.out.println("Nilai Akhir : " + na);
            status = tentukanStatus(na);
            System.out.println("Status : " + status);

            if (status == "LULUS") {
                jumlahLulus++;
            } else {
                jumlahTdkLulus++;
            }
            
            System.out.print("Tambah Nama? (y/t) : ");
            tambah = sc.next().charAt(0);
            sc.nextLine();
        } while (tambah == 'y' || tambah == 'Y');
        System.out.println();
        System.out.println("=========== REKAP ===========");
        System.out.println("Jumlah Mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah Lulus : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus : " + jumlahTdkLulus);
        sc.close();;
    }
}