import java.util.Scanner;

public class Potencia {
    public static int potencia(int base, int exp) {
        if (exp == 0) return 1;
        return base * potencia(base, exp - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero para la base: ");
        int base = sc.nextInt();

        System.out.print("Ingrese un numero para el exponente: ");
        int exp = sc.nextInt();

        System.out.println("Resultado: " + potencia(base, exp));

        sc.close();
    }
}