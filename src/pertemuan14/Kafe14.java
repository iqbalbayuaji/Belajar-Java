package pertemuan14;

import java.util.Scanner;

public class Kafe14 {
    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);
        
        int totalHargaKeseluruhan = 0;
        boolean isNext;

        System.out.print("Masukan Nama : ");
        String nama = iqbal.nextLine();

        System.out.print("Apakah Anda member : ");
        boolean isMember= iqbal.nextBoolean();

        Menu(nama, isMember);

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
            iqbal.nextLine();
            if (!isNext) {
                break;
            }
        }

        System.out.print("Masukkan kode promo: ");
        String kodePromo = iqbal.nextLine();

        int besarDiskon = hitungDiskon(totalHargaKeseluruhan, kodePromo, isMember);
        int totalBayar = totalHargaKeseluruhan - besarDiskon;

        System.out.println("\nTotal harga pesanan : Rp" + totalHargaKeseluruhan);
        System.out.println("Besar diskon        : Rp" + besarDiskon);
        System.out.println("Total yang dibayar  : Rp" + totalBayar);

    }

    public static int hitungTotalHarga14(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargatotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargatotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPromo = 0;
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskonPromo = total * 50 / 100;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskonPromo = total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        int diskonMember = 0;
        if (isMember) {
            diskonMember = total * 10 / 100;
        }

        return diskonPromo + diskonMember;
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
