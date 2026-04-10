import java.util.Scanner;

public class MCD {
    public static int mcd(int m, int n) {
        if (n == 0) return m;
        return mcd(n, m % n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese primer número: ");
        int m = sc.nextInt();

        System.out.print("Ingrese segundo número: ");
        int n = sc.nextInt();

        System.out.println("MCD: " + mcd(m, n));

        sc.close();
    }
}