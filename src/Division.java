import java.util.Scanner;

public class Division {
    public static int division(int a, int b) {
        if (a < b) return 0;
        return 1 + division(a - b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese dividendo: ");
        int a = sc.nextInt();

        System.out.print("Ingrese divisor: ");
        int b = sc.nextInt();

        System.out.println("Cociente: " + division(a, b));

        sc.close();
    }
}