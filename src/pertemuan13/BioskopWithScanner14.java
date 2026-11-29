package pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner14 {
    public static void main(String[] args) {
    Scanner iqbal = new Scanner(System.in);

    int baris, kolom;
    String nama, pilihan;
    String[][] penonton = new String[4][2];

    while (true) {
        System.out.print("Masukkan nama: ");
        nama = iqbal.nextLine(); System.out.print("Masukkan baris: ");
        baris = iqbal.nextInt(); System.out.print("Masukkan kolom: ");
        kolom = iqbal.nextInt();
        iqbal.nextLine();

        penonton[baris - 1][kolom - 1] = nama;
        System.out.print("Input penonton lainnya? (y/n): ");
        pilihan = iqbal.nextLine();
        
        if (pilihan.equalsIgnoreCase("n")) {
            break;
        }
    }        
    }
}
