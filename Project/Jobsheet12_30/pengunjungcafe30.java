public class pengunjungcafe30 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(5, tamu);

        System.out.println("\n--- Pengujian hitungTotalBelanja ---");
        int total1 = hitungTotalBelanja(15000);
        int total3 = hitungTotalBelanja(15000, 20000, 12000);
        int total5 = hitungTotalBelanja(15000, 20000, 22000, 10000, 18000);

        System.out.println("Total (1 argumen): Rp" + total1);
        System.out.println("Total (3 argumen): Rp" + total3);
        System.out.println("Total (5 argumen): Rp" + total5);
    }
}