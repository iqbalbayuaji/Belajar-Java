package pertemuan14;

import java.util.Scanner;

public class BankSampah14 {
    public static double[] inputSetoran(int n) {
        Scanner iqbal = new Scanner(System.in);

        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = iqbal.nextDouble();
        }
        return setoran;
    }

    public static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DAFTAR SETORAN NASABAH ===");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    public static double totalSetoran(double[] setoran) {
        double total = 0;

        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    public static double hitungSaldo(double berat, double hargaPerKg) {
        double saldo = berat * hargaPerKg;
        return saldo;
    }

    public static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);
        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah: ");
        int n = iqbal.nextInt();

        double[] dataSetoran = inputSetoran(n);
        tampilSetoran(dataSetoran);

        System.out.println("\n=== SALDO SETIAP NASABAH ===");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + saldo);
        }

        double totalBerat = totalSetoran(dataSetoran);
        int idxTerbanyak = nasabahTerbanyak(dataSetoran);

        System.out.println("\n====================");
        System.out.println("Total berat setoran seluruh nasabah : " + totalBerat + " kg");
        System.out.println("Nasabah dengan setoran terbanyak   : Nasabah ke-" + (idxTerbanyak + 1)
                + " (" + dataSetoran[idxTerbanyak] + " kg)");

        iqbal.close();
    }
}