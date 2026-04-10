import java.util.Scanner;

public class SumatoriaN {
    public static int suma(int n) {
        if (n == 0) return 0;
        return n + suma(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int n = sc.nextInt();

        System.out.println("Resultado: " + suma(n));

        sc.close();
    }
}