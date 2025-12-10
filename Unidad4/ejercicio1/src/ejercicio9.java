import java.util.Scanner;

public class ejercicio9 {

    public static void generarSecuencia(int n) {
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println("Par");
            } else {
                System.out.println("Impar");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa N: ");
        int N = sc.nextInt();

        generarSecuencia(N);
    }
}
