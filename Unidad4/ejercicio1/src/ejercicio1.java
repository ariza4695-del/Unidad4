import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Calculadora de Área ===");
        System.out.println("1) Círculo");
        System.out.println("2) Rectángulo");
        System.out.print("Elige una opción: ");
        int opcion = sc.nextInt();

        double area = 0;

        if (opcion == 1) {
            System.out.print("Ingresa el radio: ");
            double r = sc.nextDouble();
            area = Math.PI * r * r;
        } else if (opcion == 2) {
            System.out.print("Base: ");
            double b = sc.nextDouble();
            System.out.print("Altura: ");
            double h = sc.nextDouble();
            area = b * h;
        } else {
            System.out.println("Opción no válida.");
            return;
        }

        System.out.println("Área calculada: " + area);

        if (area > 100) {
            System.out.println("El área es mayor que 100.");
        } else {
            System.out.println("El área es menor o igual a 100.");
        }
    }
}
