package pertemuan14;

import java.util.Scanner;

public class Kafe14 {
    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);
        
        System.out.print("Masukan nama pelanggan : ");
        String nama = iqbal.nextLine();

        System.out.print("Apakah pelanggan member : ");
        boolean member = iqbal.nextBoolean();

        System.out.print("Masukan jam kunjungan : ");
        int jam = iqbal.nextInt();

        Menu(nama, member, jam);
    }

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat Datang, " + namaPelanggan + "! ");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian! ");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO CAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silahkan Pilih Menu yang Anda Inginkan");
    }
}
