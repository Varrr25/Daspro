//dengan fungsi
import java.util.Scanner;

public class HitungBalok30 {
    static int hitungLuas(int p, int l) {
    return p * l;
}

static int hitungVolume(int p, int l, int t) {
    return hitungLuas(p, l) * t;
}

static int hitungLuasPermukaanBalok(int p, int l, int t) {
    return 2 * (
        hitungLuas(p, l) +
        hitungLuas(p, t) +
        hitungLuas(l, t)
    );
}

    public static void main(String[] args) {

    int[][] balok = {
        {4, 3, 5},
        {6, 4, 3},
        {8, 5, 2}
    };

    for (int i = 0; i < balok.length; i++) {
        int p = balok[i][0];
        int l = balok[i][1];
        int t = balok[i][2];

        int luas = hitungLuasPermukaanBalok(p, l, t);
        int volume = hitungVolume(p, l, t);

        System.out.println("Balok ke-" + (i + 1));
        System.out.println("Luas Permukaan: " + luas);
        System.out.println("Volume: " + volume);
        System.out.println();
    }
}
}



// tanpa fungsi
// import java.util.Scanner;

// public class HitungBalokNoAbsen {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         int p, l, t, L, vol;

//         System.out.println("Masukkan panjang");
//         p = input.nextInt();
//         System.out.println("Masukkan lebar");
//         l = input.nextInt();
//         System.out.println("Masukkan tinggi");
//         t = input.nextInt();

//         L = p * l;
//         System.out.println("Luas persegi panjang adalah " + L);
//         vol = p * l * t;
//         System.out.println("Volume balok adalah " + vol);

//         input.close();
//     }
// }