import java.util.Scanner;
public class hitungBalok05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.print("Masukkan panjang balok: ");
        p = sc.nextInt();
        System.out.print("Masukkan lebar balok: ");
        l = sc.nextInt();
        System.out.print("Masukkan tinggi balok: ");
        t = sc.nextInt();
       
        L = hitungLuas(p, l);
        System.out.println("Luas balok: " + L);
        vol = hitungVolume(p, l, t);
        System.out.println("Volume balok: " + vol);
        sc.close();
    }
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }  
    static int hitungVolume(int pjg, int lb, int t) {
        int Volume = pjg * lb * t;
        return Volume;
    }
}
