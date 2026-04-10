import java.util.Scanner;

public class Ackermann {
    public static int ackermann(int m, int n) {
        if (m == 0) return n + 1;
        if (n == 0) return ackermann(m - 1, 1);
        return ackermann(m - 1, ackermann(m, n - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int m = sc.nextInt();

        System.out.print("Ingrese otro numero: ");
        int n = sc.nextInt();

        System.out.println("Resultado: " + ackermann(m, n));

        sc.close();
    }
}