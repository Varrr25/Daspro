
import java.util.Scanner;

public class RekapLaundry30 {

    static Scanner input = new Scanner(System.in);

    public static void inputData(String[] layanan, int[] harga,
        int[][] data, int jumlahHari) {

        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nLayanan ke-" + (i + 1));

            System.out.print("Nama layanan: ");
            layanan[i] = input.nextLine();

            System.out.print("Harga per kg: Rp");
            harga[i] = input.nextInt();

            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat cucian Hari ke-" + (j + 1) + ": ");
                data[i][j] = input.nextInt();
            }

            input.nextLine();
        }
    }

    public static void tampilData(String[] layanan, int[][] data,
        int jumlahHari) {

        System.out.println("\n================ DATA LAUNDRY ================");

        System.out.printf("%-20s", "Layanan");

        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-12s", "Hari-" + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-20s", layanan[i]);

            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf("%-12d", data[i][j]);
            }

            System.out.println();
        }
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    public static void layananTertinggi(String[] layanan, int[][] data) {
        int indeksTerbesar = 0;

        for (int i = 1; i < layanan.length; i++) {
            if (totalPerLayanan(data, i)
                    > totalPerLayanan(data, indeksTerbesar)) {
                indeksTerbesar = i;
            }
        }

        System.out.println("\nLayanan dengan cucian tertinggi: "
                + layanan[indeksTerbesar]);

        System.out.println("Total berat: "
                + totalPerLayanan(data, indeksTerbesar) + " kg");
    }

    public static int hariTersibuk(int[][] data) {
        int hariTerbesar = 0;

        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;
            int totalTerbesar = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
                totalTerbesar += data[i][hariTerbesar];
            }

            if (totalHari > totalTerbesar) {
                hariTerbesar = j;
            }
        }

        return hariTerbesar;
    }

    public static void hitungPendapatan(String[] layanan,
                                        int[] harga, int[][] data) {
        double totalPendapatan = 0;

        System.out.println("\n========== PENDAPATAN LAUNDRY ==========");

        for (int i = 0; i < layanan.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            double pendapatan = totalBerat * harga[i];

            totalPendapatan += pendapatan;

            System.out.println(layanan[i]);
            System.out.println("Total berat: " + totalBerat + " kg");
            System.out.println("Pendapatan: Rp" + pendapatan);
            System.out.println();
        }

        System.out.println("Total seluruh pendapatan: Rp"
                + totalPendapatan);
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();
        input.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0.");
            input.close();
            return;
        }

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputData(layanan, harga, data, jumlahHari);

        tampilData(layanan, data, jumlahHari);

        System.out.println("\n===== TOTAL PER LAYANAN =====");

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println(layanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(layanan, data);

        int hari = hariTersibuk(data);

        System.out.println("\nHari tersibuk: Hari ke-" + (hari + 1));

        hitungPendapatan(layanan, harga, data);

        input.close();
    }
}
