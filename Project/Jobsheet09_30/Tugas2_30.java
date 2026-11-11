
import java.util.Scanner;

public class Tugas2_30 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] menu = {
            "Nasi Goreng", "Mie Goreng", "Roti Bakar",
            "Kentang Goreng", "Teh Tarik", "Cappucino",
            "Chocolate Ice"
        };

        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("========================================");
        System.out.println("        KAFE KAMPUS - DAFTAR MENU");
        System.out.println("========================================");

        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%d. %-16s Rp %,10d%n",
                    (i + 1), menu[i], harga[i]);
        }

        System.out.println("========================================");

        String lagi;

        do {
            System.out.print("\nCari menu (nama makanan/minuman): ");
            String cari = input.nextLine();

            int idx = -1;

            for (int i = 0; i < menu.length; i++) {
                if (menu[i].equalsIgnoreCase(cari.trim())) {
                    idx = i;
                    break;
                }
            }

            if (idx != -1) {
                System.out.printf("Menu ditemukan: %s - Rp %,d%n",
                        menu[idx], harga[idx]);
            } else {
                System.out.println("Maaf, menu \"" + cari + "\" tidak tersedia.");
            }

            System.out.print("Cari menu lain? (y/n): ");
            lagi = input.nextLine();

        } while (lagi.equalsIgnoreCase("y"));

        int jumlah;

        do {
            System.out.print("\nMasukkan jumlah item yang ingin dipesan: ");

            while (!input.hasNextInt()) {
                System.out.print("Input tidak valid. Masukkan angka: ");
                input.next();
            }

            jumlah = input.nextInt();
            input.nextLine();

            if (jumlah <= 0) {
                System.out.println("Jumlah harus lebih dari 0.");
            }

        } while (jumlah <= 0);

        String[] pesanan = new String[jumlah];
        int[] hargaPesanan = new int[jumlah];
        int total = 0;

        for (int i = 0; i < jumlah; i++) {
            int idx;

            do {
                System.out.print("Pesanan ke-" + (i + 1) + " (nama menu): ");
                String nama = input.nextLine();

                idx = -1;

                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(nama.trim())) {
                        idx = j;
                        break;
                    }
                }

                if (idx == -1) {
                    System.out.println("  Menu tidak ada dalam daftar, silakan ulangi.");
                }

            } while (idx == -1);

            pesanan[i] = menu[idx];
            hargaPesanan[i] = harga[idx];
            total += harga[idx];
        }

        System.out.println("\n========================================");
        System.out.println("            DAFTAR PESANAN");
        System.out.println("========================================");

        System.out.printf("%-4s %-18s %15s%n", "No", "Menu", "Harga");
        System.out.println("----------------------------------------");

        for (int i = 0; i < jumlah; i++) {
            System.out.printf("%-4d %-18s Rp %,11d%n",
                    (i + 1), pesanan[i], hargaPesanan[i]);
        }

        System.out.println("----------------------------------------");

        System.out.printf("%-23s Rp %,11d%n", "TOTAL BIAYA", total);

        System.out.println("========================================");
        System.out.println("   Terima kasih telah memesan!");

        input.close();
    }
}
