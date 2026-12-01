package pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner14 {
    public static void main(String[] args) {
    Scanner iqbal = new Scanner(System.in);

    int baris, kolom;
    String nama, pilihan;
    String[][] penonton = new String[4][2];
    int selector;

    while (true) {
        System.out.println("======================");
        System.out.println("Pilih menu : ");
        System.out.println("1. Input Data Penonton");
        System.out.println("2. Tampilkan Data Penonton");
        System.out.println("3. Exit");
        System.out.print("Pilih menu (1/2/3) : ");

        selector = iqbal.nextInt();
        iqbal.nextLine();

        if (selector == 1) {
            while (true) {
                
                System.out.print("Masukkan nama: ");
                nama = iqbal.nextLine(); 
                
                while (true) {
                    System.out.print("Masukkan baris: ");
                    baris = iqbal.nextInt(); 
                    System.out.print("Masukkan kolom: ");
                    kolom = iqbal.nextInt();
                    iqbal.nextLine();
    
                    if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                            System.out.println("Nomor baris atau kolom tidak tersedia! Silakan masukkan kembali.");
                        } else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1] + "! Silakan pilih kursi lain.");
                        } else {
                            penonton[baris - 1][kolom - 1] = nama;
                            break;
                    }
                }
        
                penonton[baris - 1][kolom - 1] = nama;
                System.out.print("Input penonton lainnya? (y/n): ");
                pilihan = iqbal.nextLine();
        
                if (pilihan.equalsIgnoreCase("n")) {
                    break;
                }
            }

        } else if (selector == 2) {
            for (int i = 0; i < penonton.length; i++) {
                System.out.print("Baris ke-" + (i + 1) + ": ");
                for (int j = 0; j < penonton[i].length; j++) {
                    System.out.print(penonton[i][j] + (j < penonton[i].length - 1 ? "\t" : ""));
                }
                System.out.println();
            }

        } else if (selector == 3) {
            System.out.println("Program Selesai");
            break;

        } else {
            System.out.println("Input tidak valid");
        }

    }        
    }
}
