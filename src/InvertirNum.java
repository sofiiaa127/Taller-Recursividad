import java.util.Scanner;

public class InvertirNum {
    public static void invertir(int n) {
        if (n == 0) return;
        System.out.print(n % 10);
        invertir(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese número: ");
        int n = sc.nextInt();

        System.out.print("Invertido: ");
        invertir(n);

        sc.close();
    }
}