import java.util.Scanner;

public class Cadena {
    public static String copiar(String s) {
        if (s.isEmpty()) return "";
        return s.charAt(0) + copiar(s.substring(1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese texto: ");
        String texto = sc.nextLine();

        System.out.println("Copia: " + copiar(texto));

        sc.close();
    }
}