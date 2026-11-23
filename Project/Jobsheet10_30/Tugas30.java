
import java.util.Scanner;

public class Tugas30 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;

        int[][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];

        System.out.println("=== INPUT DATA SURVEI ===");

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {

                do {
                    System.out.print("Pertanyaan ke-" + (j + 1) + " (1-5): ");
                    survei[i][j] = input.nextInt();

                    if (survei[i][j] < 1 || survei[i][j] > 5) {
                        System.out.println("Jawaban harus antara 1 sampai 5!");
                    }

                } while (survei[i][j] < 1 || survei[i][j] > 5);
            }
        }

        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            int total = 0;

            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                total += survei[i][j];
            }

            double rataRata = (double) total / JUMLAH_PERTANYAAN;

            System.out.printf("Responden ke-%d: %.2f%n", (i + 1), rataRata);
        }

        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");

        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            int total = 0;

            for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                total += survei[i][j];
            }

            double rataRata = (double) total / JUMLAH_RESPONDEN;

            System.out.printf("Pertanyaan ke-%d: %.2f%n", (j + 1), rataRata);
        }

        int totalKeseluruhan = 0;

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                totalKeseluruhan += survei[i][j];
            }
        }

        double rataRataKeseluruhan = (double) totalKeseluruhan /
                (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN);

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.printf("Rata-rata seluruh survei: %.2f%n",
                rataRataKeseluruhan);

        input.close();
    }
}
