import java.util.Scanner;

public class percobaan3 {

    static double hitungLaba(double saldo, double persentase, int tahun) {
        if (tahun == 0) {
            return saldo;
        } else {
            return (1 + persentase / 100) *
                   hitungLaba(saldo, persentase, tahun - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Saldo awal : ");
        double saldoAwal = sc.nextDouble();
        System.out.print("Lama investasi (tahun) : ");
        int tahun = sc.nextInt();

        System.out.println("\nHasil investasi:");
        System.out.print("Laba 5% : Rp");
        System.out.println(hitungLaba(saldoAwal, 5, tahun));
        System.out.print("Laba 10% : Rp");
        System.out.println(hitungLaba(saldoAwal, 10, tahun));

        sc.close();
    }
}