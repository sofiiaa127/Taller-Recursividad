import java.util.Scanner;

public class Vector {
    public static int suma(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + suma(arr, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de elementos: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese valor: ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Suma: " + suma(arr, n));

        sc.close();
    }
}