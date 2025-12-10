import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] datos = {3, 8, 12, 20, 5, 9, 15};

        System.out.print("Número a buscar: ");
        int num = sc.nextInt();

        int i = 0;
        boolean encontrado = false;

        while (i < datos.length) {
            if (datos[i] == num) {
                System.out.println("Encontrado en la posición: " + i);
                encontrado = true;
                break;
            }
            i++;
        }

        if (!encontrado) {
            System.out.println("No se encontró el número.");
        }
    }
}
