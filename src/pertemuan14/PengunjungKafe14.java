package pertemuan14;

public class PengunjungKafe14 {
    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1, tamu);

        System.out.println("Total belanja (1 item) : Rp" + hitungTotalBelanja(15000));
        System.out.println("Total belanja (3 item) : Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total belanja (5 item) : Rp" + hitungTotalBelanja(15000, 20000, 12000, 10000, 18000));
    }

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);

        System.out.println("Daftar Nama Pengunjung: ");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
        System.out.println();
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
}
