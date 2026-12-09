import java.util.Scanner;
public class NilaiMhs30 {

    public static double hitungNilaiAkhir(double kuis, double uts,double uas, double rataTugas) {
        double nilaiAkhir = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
        return nilaiAkhir;
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        String tambah;

        do {
            System.out.println("\n===== INPUT NILAI MAHASISWA =====");
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.next();

            double kuis;
            do {
                System.out.print("Nilai Kuis: ");
                kuis = sc.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            double uts;
            do {
                System.out.print("Nilai UTS: ");
                uts = sc.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            double uas;
            do {
                System.out.print("Nilai UAS: ");
                uas = sc.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                double nilaiTugas;

                do {
                    System.out.print("Nilai Tugas ke-" + (i + 1) + ": ");
                    nilaiTugas = sc.nextDouble();

                    if (nilaiTugas < 0 || nilaiTugas > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (nilaiTugas < 0 || nilaiTugas > 100);
                totalTugas += nilaiTugas;
            }

            double rataTugas = totalTugas / 5;
            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.println("\n===== HASIL NILAI MAHASISWA =====");
            System.out.println("Nama           : " + nama);
            System.out.println("Rata-rata Tugas: " + rataTugas);
            System.out.println("Nilai Akhir    : " + nilaiAkhir);
            System.out.println("Status         : " + status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = sc.next();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n===== REKAP AKHIR MAHASISWA =====");
        System.out.println("Jumlah Mahasiswa : " + jumlahMahasiswa);
        System.out.println("Jumlah Lulus     : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus: " + jumlahTidakLulus);

        sc.close();
    }
}
