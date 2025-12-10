import java.util.Scanner;

public class ejercicio5 {

    public static String clasificarCalificacion(int c) {
        if (c >= 90) return "Sobresaliente";
        else if (c >= 80) return "Notable";
        else if (c >= 70) return "Aprobatorio";
        else return "Reprobatorio";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa calificación: ");
        int cal = sc.nextInt();

        System.out.println("Resultado: " + clasificarCalificacion(cal));
    }
}
