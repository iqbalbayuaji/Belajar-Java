package pertemuan14;

import java.util.Scanner;

public class KubusLimas14 {
    public static int luasPersegi(int s) {
        int luas = s * s;
        return luas;
    }

    public static int volumeKubus(int s) {
        int volume = luasPersegi(s) * s;
        return volume;
    }

    public static int luasPermukaanKubus(int s) {
        int luasPermukaan = 6 * luasPersegi(s);
        return luasPermukaan;
    }

    public static double volumeLimasPersegi(int s, int t) {
        double volumeLimas = (luasPersegi(s) * t) / 3.0;
        return volumeLimas;
    }

    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);
        int pilihan;

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Hitung Volume Kubus");
            System.out.println("2. Hitung Luas Permukaan Kubus");
            System.out.println("3. Hitung Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-3): ");
            pilihan = iqbal.nextInt();

            if (pilihan == 0) {
                System.out.println("Program selesai.");
                break;
            } else if (pilihan == 1) {
                System.out.print("Masukkan panjang sisi kubus: ");
                int s = iqbal.nextInt();
                System.out.println("Volume Kubus = " + volumeKubus(s));
            } else if (pilihan == 2) {
                System.out.print("Masukkan panjang sisi kubus: ");
                int s = iqbal.nextInt();
                System.out.println("Luas Permukaan Kubus = " + luasPermukaanKubus(s));
            } else if (pilihan == 3) {
                System.out.print("Masukkan panjang sisi alas limas: ");
                int s = iqbal.nextInt();
                System.out.print("Masukkan tinggi limas: ");
                int t = iqbal.nextInt();
                System.out.println("Volume Limas Persegi = " + volumeLimasPersegi(s, t));
            } else {
                System.out.println("Pilihan menu tidak valid!");
            }
        }

        iqbal.close();
    }
}
