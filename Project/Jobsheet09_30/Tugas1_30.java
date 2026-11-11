
import java.util.Scanner;

public class Tugas1_30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = sc.nextInt();

        int[] nilai = new int[jumlah];

        int total = 0;
        int tertinggi = 0;
        int terendah = 0;

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilai[i] = sc.nextInt();

            total += nilai[i];

            if (i == 0) {
                tertinggi = nilai[i];
                terendah = nilai[i];
            } else {
                if (nilai[i] > tertinggi) {
                    tertinggi = nilai[i];
                }

                if (nilai[i] < terendah) {
                    terendah = nilai[i];
                }
            }
        }

        double rataRata = (double) total / jumlah;

        System.out.println("\n===== HASIL NILAI MAHASISWA =====");
        System.out.println("Rata-rata nilai : " + rataRata);
        System.out.println("Nilai tertinggi : " + tertinggi);
        System.out.println("Nilai terendah  : " + terendah);

        System.out.println("\n===== DAFTAR NILAI MAHASISWA =====");

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Mahasiswa ke-" + (i + 1));
            System.out.print(" | Nilai: " + nilai[i]);

            if (nilai[i] >= 60) {
                System.out.println(" | Status: LULUS");
            } else {
                System.out.println(" | Status: TIDAK LULUS");
            }
        }

        sc.close();
    }
}
