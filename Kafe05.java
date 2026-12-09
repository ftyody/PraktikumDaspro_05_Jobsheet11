import java.util.Scanner;
public class Kafe05 {
public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
    System.out.println("Selamat datang, " + namaPelanggan + "!!");
    
    if (isMember) {
        System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!!");
    }

    if (jamKunjung >= 14 && jamKunjung <= 16) {
        System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
    }
    
    System.out.println("========== MENU RESTO KAFE =========");
    System.out.println("1. Kopi Hitam - Rp 15,000");
    System.out.println("2. Cappuccino - Rp 20,000");
    System.out.println("3. Latte - Rp 22,000");
    System.out.println("4. Teh Tarik - Rp 12,000");
    System.out.println("5. Roti Bakar - Rp 10,000");
    System.out.println("6. Mie Goreng - Rp 18,000");
    System.out.println("====================================");
    System.out.println("Silakan pilih menu yang Anda inginkan.");
}
public static int hitungTotalHarga05(int pilihanMenu, int banyakItem, boolean isMember, int jamKunjung) {
    int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

    int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

    int diskon = 0;
    if (isMember) {
        diskon += 10;
    }
    boolean isMinuman = pilihanMenu >= 1 && pilihanMenu <= 4;
    if (jamKunjung >= 14 && jamKunjung <= 16 && isMinuman) {
        diskon += 20;
    }
    int potongan = hargaTotal * diskon / 100;
    return hargaTotal - potongan;
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Masukkan nama pelanggan: ");
    String namaPelanggan = sc.nextLine();
    System.out.print("Apakah pelanggan member? (y/n): ");
    boolean isMember = sc.nextLine().equalsIgnoreCase("y");
    System.out.print("Masukkan jam kunjung (0-23): ");
    int jamKunjung = sc.nextInt();

    Menu(namaPelanggan, isMember, jamKunjung);

    System.out.print("\nMasukan nomor menu yang ingin dipesan: ");
    int pilihanMenu = sc.nextInt();
    System.out.print("Masukkan jumlah item yang ingin dipesan: ");
    int banyakItem = sc.nextInt();

    int totalBayar = hitungTotalHarga05(pilihanMenu, banyakItem, isMember, jamKunjung);
System.out.println("Total harga untuk pesanan anda: Rp " + totalBayar);
    sc.close();
}
}    
