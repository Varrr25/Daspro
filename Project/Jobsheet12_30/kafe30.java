
import java.util.Scanner;

public class kafe30 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
    }

    public static int hitungTotalHarga30(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskon = total * 50 / 100;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskon = total * 30 / 100;
        } else if (!kodePromo.equalsIgnoreCase("TIDAK")) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += total * 10 / 100;
        }

        return diskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean isMember = true;

        Menu("Andi", isMember);

        int totalBayar = 0;
        String ulang;

        do {
            System.out.print("\nMasukkan nomor menu: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item: ");
                int banyakItem = sc.nextInt();

                int total = hitungTotalHarga30(pilihanMenu, banyakItem);
                totalBayar += total;

                System.out.println("Total harga menu: Rp" + total);
            }

            System.out.print("Apakah ingin memesan menu lain? (y/t): ");
            ulang = sc.next();

        } while (ulang.equalsIgnoreCase("y"));

        System.out.print("\nMasukkan kode promo (DISKON50/DISKON30/TIDAK): ");
        String kodePromo = sc.next();

        int diskon = hitungDiskon(totalBayar, kodePromo, isMember);

        int totalAkhir = totalBayar - diskon;

        System.out.println("\n===== RINCIAN PEMBAYARAN =====");
        System.out.println("Total harga : Rp" + totalBayar);
        System.out.println("Besar diskon: Rp" + diskon);
        System.out.println("Total bayar : Rp" + totalAkhir);

        sc.close();
    }
}
