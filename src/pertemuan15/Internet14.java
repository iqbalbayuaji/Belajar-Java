package pertemuan15;

import java.util.Scanner;

public class Internet14 {
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = 5 - jumlahGagal;
        double rata = 0;

        if (jumlahBerhasil == 0) {
            rata = 0;
        } else {
            for (int i = 0; i < hasilUji.length; i++) {
                if (hasilUji[i] != 0) {
                    total += hasilUji[i];
                }
            }
            rata = total / jumlahBerhasil;
        }

        return rata;
    }

    public static String tentukanStatus(double rataRata) {
        String status;
        if (rataRata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + ": ");
            hasilUji[i] = iqbal.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);

        System.out.println("\n===================================");
        System.out.println("Jumlah uji gagal : " + jumlahGagal);
        System.out.println("Rata-rata        : " + rataRata);
        System.out.println("Status           : " + status);

    }
}