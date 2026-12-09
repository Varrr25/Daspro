
import java.util.Scanner;

public class tugas1 {

    static int ganjilRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + ganjilRekursif(n - 1);
        }
    }

    static int ganjilIteratif(int n) {
        int jumlah = 0;
        for (int i = 1; i <= n; i++) {
            jumlah += (2 * i - 1);
        }
        return jumlah;
    }

    static int genapRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n) + genapRekursif(n - 1);
        }
    }

    static int genapIteratif(int n) {
        int jumlah = 0;
        for (int i = 1; i <= n; i++) {
            jumlah += (2 * i);
        }
        return jumlah;
    }

    static void cetakGanjil(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print((2 * i - 1));
            if (i < n) {
                System.out.print(" + ");
            }
        }
    }

    static void cetakGenap(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i);
            if (i < n) {
                System.out.print(" + ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("\nBilangan Ganjil:");
        System.out.println("Rekursif:");
        cetakGanjil(n);
        System.out.println(" = " + ganjilRekursif(n));
        System.out.println("\nIteratif:");
        cetakGanjil(n);
        System.out.println(" = " + ganjilIteratif(n));
        System.out.println("\nBilangan Genap:");
        System.out.println("Rekursif:");
        cetakGenap(n);
        System.out.println(" = " + genapRekursif(n));
        System.out.println("\nIteratif:");
        cetakGenap(n);
        System.out.println(" = " + genapIteratif(n));

        sc.close();
    }
}
