import java.util.Scanner;

public class RekapLaundry05 {

    static Scanner sc = new Scanner(System.in);

    static void inputLayanan(String[] layanan, int[] harga) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + " (Rp): ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    static void inputData(int[][] data, String[] layanan) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=========== REKAP BERAT CUCIAN (kg) ===========");
        System.out.print("Layanan\tHarga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.print("\tHari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\tRp" + harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("\t" + data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int nomorLayanan) {
        int total = 0;
        for (int j = 0; j < data[nomorLayanan].length; j++) {
            total += data[nomorLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int layananTerbesar = 0;
        for (int i = 1; i < layanan.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, layananTerbesar)) {
                layananTerbesar = i;
            }
        }
        System.out.println("\nLayanan dengan total cucian tertinggi: " + layanan[layananTerbesar]
                + " (" + totalPerLayanan(data, layananTerbesar) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int hariTerbesar = 0;
        int totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                hariTerbesar = j;
            }
        }
        return hariTerbesar;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;
        System.out.println("\n=========== PENDAPATAN PER LAYANAN ===========");
        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan selama " + data[0].length + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        System.out.println();
        inputLayanan(layanan, harga);

        inputData(data, layanan);

        tampilData(data, layanan, harga);

        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTertinggi(data, layanan);

        int hariSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (hariSibuk + 1));

        hitungPendapatan(data, layanan, harga);

        sc.close();
    }
}