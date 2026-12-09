import java.util.Scanner;

public class percobaan2 {
    static int hitunhPangkat(int x, int y) {
        if (y == 0) {
            return 1;
        } else {
            return x * hitunhPangkat(x, y - 1);
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;

        for (int i = 1; i <= y; i++) {
            hasil *= x;
        }

        return hasil;
    }

    static void cetakDeret(int x, int y) {
        if (y == 0) {
            System.out.print("1");
        } else {
            System.out.print(x + " x ");
            cetakDeret(x, y - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bilangan yang dihitung : ");
        int bilangan = sc.nextInt();
        System.out.print("Pangkat : ");
        int pangkat = sc.nextInt();

        System.out.print("Deret perhitungan : ");
        cetakDeret(bilangan, pangkat);
        System.out.println(" = " + hitunhPangkat(bilangan, pangkat));

        System.out.print("Deret perhitungan Iteratif : ");
        cetakDeret(bilangan, pangkat);
        System.out.println(" = " + hitungPangkatIteratif(bilangan, pangkat));
    }

}