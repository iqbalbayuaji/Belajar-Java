package pertemuan14;

import java.util.Scanner;

public class HitungBalok14 {
    public static void main(String[] args) {
        Scanner iqbal = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukan Panjang: ");
        p = iqbal.nextInt();

        System.out.print("Masukan lebar: ");
        l = iqbal.nextInt();
        System.out.print("Masukan Tinggi: ");
        t = iqbal.nextInt();
        
        L = p * l;
        System.out.println("Luas persegi panjang adalah" + L);

        vol = p * l * t;
        System.out.println("Volume Balok: " + vol);
    }

    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    
}
