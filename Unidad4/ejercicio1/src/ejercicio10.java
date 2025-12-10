import java.util.Scanner;

public class ejercicio10 {

    public static float calcularPromedio(float[] arr, int tam) {
        float suma = 0;

        for (int i = 0; i < tam; i++) {
            suma += arr[i];
        }

        return suma / tam;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float[] califs = new float[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Calificación " + (i+1) + ": ");
            califs[i] = sc.nextFloat();
        }

        float prom = calcularPromedio(califs, 5);

        System.out.println("El promedio de las 5 calificaciones es: " + prom);
    }
}
