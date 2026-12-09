
import java.util.Scanner;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Tugas2 {

    static DecimalFormat formatRupiah() {
        DecimalFormatSymbols simbol =
            new DecimalFormatSymbols(new Locale("id", "ID"));
        simbol.setGroupingSeparator('.');
        simbol.setDecimalSeparator(',');
        return new DecimalFormat("#,##0.00", simbol);
    }

    static double hitungDiskon(double harga, int tahap, int totalTahap) {
        if (tahap > totalTahap) {
            return harga;
        } else {
            harga = harga * 0.90;
            System.out.print("Harga setelah diskon tahap");
            System.out.println(tahap + ": Rp" + formatRupiah().format(harga));
            return hitungDiskon(harga, tahap + 1, totalTahap);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan harga awal: ");
        double harga = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahap = sc.nextInt();

        System.out.println();
        double hasil = hitungDiskon(harga, 1, tahap);
        System.out.print("\nHarga akhir: Rp");
        System.out.print(formatRupiah().format(hasil));

        sc.close();
    }
}
