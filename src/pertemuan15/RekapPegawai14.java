package pertemuan15;

import java.util.Scanner;

public class RekapPegawai14 {
    static int JUMLAH_HARI = 5;

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int maxJam = jamPegawai[0];
        for (int j = 1; j < jamPegawai.length; j++) {
            if (jamPegawai[j] > maxJam) {
                maxJam = jamPegawai[j];
            }
        }
        return maxJam;
    }

    public static String tentukanStatusLembur(int totalJam) {
        String status;
        if (totalJam > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = iqbal.nextInt();
        iqbal.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][JUMLAH_HARI];
        int[] totalPerHari = new int[JUMLAH_HARI];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nMasukkan nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = iqbal.nextLine();

            int totalJamPegawai = 0;
            for (int j = 0; j < JUMLAH_HARI; j++) {
                while (true) {
                    System.out.print("Jam kerja hari ke-" + (j + 1));
                    int jam = iqbal.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
                totalJamPegawai += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }
            iqbal.nextLine();

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJamPegawai);

            System.out.println("-> Pegawai: " + nama[i]+ ", Total Jam: " + totalJamPegawai + ", Jam Terbanyak/Hari: " + jamTerbanyak + ", Status: " + statusLembur);
        }

        int maxJamHari = totalPerHari[0];
        int hariTertinggi = 1;

        System.out.println("\n=========================");
        for (int j = 0; j < JUMLAH_HARI; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalPerHari[j] + " jam");
            if (totalPerHari[j] > maxJamHari) {
                maxJamHari = totalPerHari[j];
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari tertinggi: Hari ke-" + hariTertinggi + " (" + maxJamHari + " jam)");

    }
}
