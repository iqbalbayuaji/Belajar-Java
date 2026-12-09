package pertemuan14;

import java.util.Scanner;

public class RekapLaundry14 {
    public static void inputData(int[][] data, String[] layanan, String[] hari) {
        Scanner iqbal = new Scanner(System.in);
        for (int i = 0; i < data.length; i++) {
            System.out.println("\n=== Input Berat Cucian Layanan: " + layanan[i] + " ===");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Hari " + hari[j] + " (kg): ");
                data[i][j] = iqbal.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN ===");
        System.out.print("Layanan\t\tHarga/kg\t");
        for (String h : hari) {
            System.out.print(h + "\t");
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.print(layanan[i] + "\tRp" + harga[i] + "\t\t");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int beratMax = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int totalSaatIni = totalPerLayanan(data, i);
            if (totalSaatIni > beratMax) {
                beratMax = totalSaatIni;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan total berat cucian tertinggi: "
                + layanan[idxMax] + " (" + beratMax + " kg)");
    }

    public static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int totalMax = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > totalMax) {
                totalMax = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    public static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatanKeseluruhan = 0;
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * harga[i];
            totalPendapatanKeseluruhan += pendapatanLayanan;
            System.out.println(layanan[i] + " (" + beratLayanan + " kg): Rp" + pendapatanLayanan);
        }
        System.out.println("Total Pendapatan Selama 6 Hari: Rp" + totalPendapatanKeseluruhan);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express\t"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[4][6];

        inputData(data, layanan, hari);
        tampilTabel(data, layanan, harga, hari);
        tampilLayananTertinggi(data, layanan);

        int idxHariSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHariSibuk]);

        tampilPendapatan(data, layanan, harga);
    }
}
