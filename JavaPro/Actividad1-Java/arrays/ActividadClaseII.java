import java.util.Scanner;

public class ActividadClaseII {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Dime tres numeros pares: ");
        int eleccion = 0;

        for (int i = 1; i <= 3; i++) {
            do {
                System.out.println("Dime el numero " + i + " : ");
                eleccion = scanner.nextInt();
            } while (eleccion % 2 != 0);
        }

        int suma = 0;
        String desglose = "";

        for (int k = 1; k < eleccion; k++) {
            if (eleccion % k == 0) {
                suma += k;
                if (desglose.isEmpty()) {
                    desglose = String.valueOf(k);
                } else {
                    desglose = desglose + " + " + k;
                }
            }
        }
        if (!desglose.isEmpty()) {
            System.out.println(eleccion + " -> " + suma + " (" + desglose + ") ");
        } else {
            System.out.println(eleccion + " -> " + suma);
        }

        System.out.println("Ya se han introducido los 3 pares");
        scanner.close();
    }
}
