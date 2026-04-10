import java.util.Scanner;

public class SumaDigitos {
    public static int suma(int n) {
        if (n == 0) return 0;
        return (n % 10) + suma(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número con dos o mas digitos: ");
        int n = sc.nextInt();

        System.out.println("Suma de dígitos: " + suma(n));

        sc.close();
    }
}