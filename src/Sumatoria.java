import java.util.Scanner;

public class Sumatoria {
    
    public static double suma(int n) {
        if (n == 1) return 1; 
        return (1.0 / n) + suma(n - 1); 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("El número debe ser mayor que 0");
        } else {
            System.out.println("Resultado: " + suma(n));
        }

        sc.close();
    }
}