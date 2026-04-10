import java.util.Scanner;

public class SumaMatriz {
    public static int suma(int[][] m, int i, int j, int f, int c) {
        if (i == f) return 0;
        if (j == c) return suma(m, i + 1, 0, f, c);
        return m[i][j] + suma(m, i, j + 1, f, c);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Filas: ");
        int f = sc.nextInt();

        System.out.print("Columnas: ");
        int c = sc.nextInt();

        int[][] m = new int[f][c];

        for (int i = 0; i < f; i++)
            for (int j = 0; j < c; j++) {
                System.out.print("Valor [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }

        System.out.println("Suma matriz: " + suma(m, 0, 0, f, c));

        sc.close();
    }
}