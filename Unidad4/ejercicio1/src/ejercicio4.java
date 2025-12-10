import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un valor: ");
        double valor = sc.nextDouble();

        System.out.println("1) Km a millas");
        System.out.println("2) °C a °F");
        System.out.println("3) Metros a pies");
        System.out.print("Elige opción: ");
        int op = sc.nextInt();

        switch (op) {
            case 1:
                System.out.println("Resultado: " + (valor * 0.621371));
                break;
            case 2:
                System.out.println("Resultado: " + (valor * 9/5 + 32));
                break;
            case 3:
                System.out.println("Resultado: " + (valor * 3.28084));
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }
}
