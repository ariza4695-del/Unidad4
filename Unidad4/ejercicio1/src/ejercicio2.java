import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clave = "ingenieria2025";
        int intentos = 0;

        while (intentos < 3) {
            System.out.print("Introduce la contraseña: ");
            String entrada = sc.nextLine();

            if (entrada.equals(clave)) {
                System.out.println("Acceso concedido");
                return;
            } else {
                System.out.println("Contraseña incorrecta");
                intentos++;
            }
        }

        System.out.println("Acceso denegado. Contacte a soporte.");
    }
}
