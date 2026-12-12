package pertemuan15;

import java.util.Scanner;

public class NilaiMhs14 {
    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);

        double kuis, uts, uas;
        double[] tugas = new double[5];
        double totalTugas = 0;
        double rataTugas, nA;

        char tambah;
        String nama, status;

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        do {
            System.out.print("Masukan Nama: ");
            nama = iqbal.nextLine();
            jumlahMhs++;

            nA = 0.0;
            rataTugas = 0.0;
            totalTugas = 0.0;

            do {
                System.out.print("Masukan Nilai Kuis: ");
                kuis = iqbal.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai Tidak Valid!");
                    continue;
                }                
            } while (kuis < 0 || kuis > 100);
            iqbal.nextLine();

            do {
                System.out.print("Masukan Nilai UTS: ");
                uts = iqbal.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai Tidak Valid!");
                }                 
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Masukan Nilai UAS: ");
                uas = iqbal.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai Tidak Valid!");
                }     

            } while (uas < 0 || uas > 100);

            for (int i = 0; i < tugas.length; i++) {
                do {
                    System.out.print("Masukan Nilai Tugas ke-" +(i+1) +": ");
                    tugas[i] = iqbal.nextDouble();

                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai Tidak Valid!");
                    }
                    
                } while (tugas[i] < 0 || tugas[i] > 100);
                totalTugas += tugas[i];
            }
            rataTugas = totalTugas / tugas.length;
            System.out.println("Rata Rata Tugas: " + rataTugas);

            nA = hitungNa(rataTugas, uas, uts, kuis);
            System.out.println("Nilai Akhir: " + nA);

            status = tentukanStatus(nA);
            System.out.println("Status Kelulusan: " + status);

            if (status.equalsIgnoreCase("Lulus")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            
            System.out.print("Apakah mau lanjut(y/t)?");
            tambah = iqbal.next().charAt(0);
            iqbal.nextLine();

            
        } while (tambah == 'y');

        System.out.println("Jumlah Mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah Mahasiswa Lulus: " + jumlahLulus);
        System.out.println("Jumlah Mahasiswa Tidak Lulus: " + jumlahTidakLulus);
    }

    static double hitungNa(double rataTugas, double uas, double uts, double kuis) {
        double Na = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
        
        return Na;
    }

    static  String tentukanStatus(double nA) {
        String status;

        if (nA > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }

        return status;
    }
}
