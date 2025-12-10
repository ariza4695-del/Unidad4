import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A, B;

        System.out.print("Inicio del rango: ");
        A = sc.nextInt();
        System.out.print("Fin del rango: ");
        B = sc.nextInt();

        if (A > B) {
            System.out.println("El inicio debe ser menor o igual al fin.");
            return;
        }

        int suma = 0;
        for (int i = A; i <= B; i++) {
            suma += i;
        }

        System.out.println("La suma del rango es: " + suma);
    }
}
