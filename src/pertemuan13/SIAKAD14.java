package pertemuan13;

import java.util.Scanner;

public class SIAKAD14 {
    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);
        System.out.print("Masukan Jumlah Mahasiswa : ");
        int jmlSiswa = iqbal.nextInt();
        System.out.print("Masukan Jumlah Mata Kuliah : ");
        int jmlMatkul = iqbal.nextInt();

        int[][] nilai = new int[jmlSiswa][jmlMatkul];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input Nilai Mahasiswa ke-"+(i+1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai Mata Kuliah ke "+(j+1)+": ");
                nilai[i][j] = iqbal.nextInt();
                totalPerSiswa+=nilai[i][j];
            }

            System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }

            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }
    }
}
