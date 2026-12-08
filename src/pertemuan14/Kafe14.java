package pertemuan14;

import java.util.Scanner;

public class Kafe14 {
    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);
        
        int totalHargaKeseluruhan = 0;
        boolean isNext;

        Menu("Andi", true);

        while (true) {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = iqbal.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = iqbal.nextInt();
            iqbal.nextLine();

            totalHargaKeseluruhan += hitungTotalHarga14(pilihanMenu, banyakItem);

            System.out.print("Apakah ingin memesan menu lain? (true/false): ");
            isNext = iqbal.nextBoolean();
            if (!isNext) {
                break;
            }
        }

        System.out.println("Total harga untuk pesanan Anda: " + totalHargaKeseluruhan);

    }

    public static int hitungTotalHarga14(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargatotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargatotal;
    }

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat Datang, " + namaPelanggan + "! ");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian! ");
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
