package pertemuan14;

public class PengunjungKafe14 {
    public static void main(String[] args) {
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi");
        daftarPengunjung("Ali", "Budi", "Citra");
    }

    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung: ");

        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- "+ namaPengunjung[i]);            
        }
    }
}
