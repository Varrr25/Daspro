
import java.util.Scanner;
import java.util.Arrays;

public class SearchNilai30 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int jumlah = input.nextInt();

        int[] nilai = new int[jumlah];

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            nilai[i] = input.nextInt();
        }

        System.out.println("Isi array: " + Arrays.toString(nilai));

        System.out.print("Masukkan nilai yang ingin dicari: ");
        int key = input.nextInt();

        boolean ditemukan = false;

        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key +
                        " ditemukan pada indeks ke-" + i);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Nilai yang dicari tidak ditemukan!");
            System.out.println("Nilai " + key +
                    " tidak terdapat dalam array " + Arrays.toString(nilai));
            System.out.println("Silakan periksa kembali nilai yang Anda masukkan.");
        }

        input.close();
    }
}
