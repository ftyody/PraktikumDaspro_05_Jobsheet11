import java.util.Scanner;

public class RekapLaundry05 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat cucian hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n=========== REKAP BERAT CUCIAN (kg) ===========");
        System.out.print("Layanan\t\tHarga/kg");
        for (int j = 0; j < hari.length; j++) {
            System.out.print("\t" + hari[j]);
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\t");
            if (layanan[i].length() < 8) {
                System.out.print("\t");
            }
            System.out.print("Rp" + harga[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("\t" + data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int NomorLayanan) {
        int total = 0;
        for (int j = 0; j < data[NomorLayanan].length; j++) {
            total += data[NomorLayanan][j];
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
        int layananTerbesar = 0;
        int totalMax = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > totalMax) {
                totalMax = totalHari;
                layananTerbesar = j;
            }
        }
        return layananTerbesar;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;
        System.out.println("\n=========== PENDAPATAN PER LAYANAN ===========");
        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan selama 6 hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[4][6];

        inputData(data, layanan, hari);

        tampilData(data, layanan, harga, hari);

        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTertinggi(data, layanan);

        int hariSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[hariSibuk]);

        hitungPendapatan(data, layanan, harga);

        sc.close();
    }
}