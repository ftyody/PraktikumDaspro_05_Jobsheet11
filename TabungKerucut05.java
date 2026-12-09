import java.util.Scanner;
public class TabungKerucut05 {

	public static double luasLingkaran(double r) {
		return Math.PI * r * r;
	}

	public static double volumeTabung(double r, double t) {
		return luasLingkaran(r) * t;
	}

	public static double luasPermukaanTabung(double r, double t) {
		return 2 * luasLingkaran(r) + 2 * Math.PI * r * t;
	}

	public static double volumeKerucut(double r, double t) {
		return volumeTabung(r, t) / 3;
	}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		int pilihan;

		do {
			System.out.println("\n=== Menu Perhitungan ===");
			System.out.println("1. Luas lingkaran");
			System.out.println("2. Volume tabung");
			System.out.println("3. Luas permukaan tabung");
			System.out.println("4. Volume kerucut");
			System.out.println("0. Keluar");
			System.out.print("Pilih menu: ");
			pilihan = sc.nextInt();

			double r, t;
			switch (pilihan) {
				case 1:
					System.out.print("Masukkan jari-jari (r): ");
					r = sc.nextDouble();
					System.out.println("Luas lingkaran: " + luasLingkaran(r));
					break;
				case 2:
					System.out.print("Masukkan jari-jari (r): ");
					r = sc.nextDouble();
					System.out.print("Masukkan tinggi (t): ");
					t = sc.nextDouble();
					System.out.println("Volume tabung: " + volumeTabung(r, t));
					break;
				case 3:
					System.out.print("Masukkan jari-jari (r): ");
					r = sc.nextDouble();
					System.out.print("Masukkan tinggi (t): ");
					t = sc.nextDouble();
					System.out.println("Luas permukaan tabung: " + luasPermukaanTabung(r, t));
					break;
				case 4:
					System.out.print("Masukkan jari-jari (r): ");
					r = sc.nextDouble();
					System.out.print("Masukkan tinggi (t): ");
					t = sc.nextDouble();
					System.out.println("Volume kerucut: " + volumeKerucut(r, t));
					break;
				case 0:
					System.out.println("Program selesai.");
					break;
				default:
					System.out.println("Pilihan tidak valid.");
			}
		} while (pilihan != 0);

		sc.close();
    }
}
