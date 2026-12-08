import java.util.Scanner;

public class Pegawai_30 {
    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbesar = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }
        return terbesar;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Masukkan nama: ");
            nama[i] = sc.next();

            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
            }
        }

        System.out.println("\n===== REKAP JAM KERJA PEGAWAI =====");

        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;

            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println("\nNama Pegawai : " + nama[i]);
            System.out.println("Total Jam    : " + totalJam);
            System.out.println("Jam Terbanyak: " + jamTerbanyak);
            System.out.println("Status       : " + status);
        }

        int[] totalHari = new int[5];
        System.out.println("\n===== TOTAL JAM KERJA PER HARI =====");

        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < jumlahPegawai; i++) {
                totalHari[j] += jamKerja[i][j];
            }

            System.out.println("Hari ke-" + (j + 1) + " : " + totalHari[j] + " jam");
        }

        int hariTertinggi = 0;
        for (int i = 1; i < 5; i++) {
            if (totalHari[i] > totalHari[hariTertinggi]) {
                hariTertinggi = i;
            }
        }

        System.out.println("\nHari dengan total jam tertinggi: Hari ke-"
                + (hariTertinggi + 1));
        System.out.println("Total jam: " + totalHari[hariTertinggi] + " jam");

        sc.close();
    }
}
