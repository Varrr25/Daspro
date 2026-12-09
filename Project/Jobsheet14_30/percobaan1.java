public class percobaan1 {
    static int faktoriaRekursif(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * faktoriaRekursif(n - 1);
        }
    }

    static int faktoriaIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor *= i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        System.out.println(faktoriaRekursif(5));
        System.out.println(faktoriaIteratif(5));
    }
}