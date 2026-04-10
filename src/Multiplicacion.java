import java.util.Scanner;

public class Multiplicacion {
    public static int multiplicar(int a, int b) {
        if (b == 0) return 0;
        return a + multiplicar(a, b - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese primer número: ");
        int a = sc.nextInt();

        System.out.print("Ingrese segundo número: ");
        int b = sc.nextInt();

        System.out.println("Resultado: " + multiplicar(a, b));

        sc.close();
    }
}