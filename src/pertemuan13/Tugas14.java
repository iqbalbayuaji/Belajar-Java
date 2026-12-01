package pertemuan13;

import java.util.Scanner;

public class Tugas14 {
    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);
        int[][] survei = new int[10][6];
        double totalKeseluruhan = 0;

        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                while (true) {
                    System.out.print("Nilai pertanyaan ke-" + (j + 1) + " (1-5): ");
                    int nilai = iqbal.nextInt();
                    if (nilai >= 1 && nilai <= 5) {
                        survei[i][j] = nilai;
                        totalKeseluruhan += nilai;
                        break;
                    } else {
                        System.out.println("Input tidak valid! Masukkan angka antara 1 sampai 5.");
                    }
                }
            }
        }

        System.out.println("\n===============================");
        for (int i = 0; i < survei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            System.out.println("Responden ke-" + (i + 1) + ": " + (totalResponden / survei[i].length));
        }

        System.out.println("\n===============================");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }
            System.out.println("Pertanyaan ke-" + (j + 1) + ": " + (totalPertanyaan / survei.length));
        }

        double rataKeseluruhan = totalKeseluruhan / (survei.length * survei[0].length);
        System.out.println("\n===============================");
        System.out.println("Nilai rata-rata keseluruhan: " + rataKeseluruhan);

        iqbal.close();
    }        
}
