import java.util.Scanner;

public class distribucinAsientos {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int numeroFilas = 0;
        int asientosFilas = 0;

        do {
            System.out.print("Introduce el número de filas (entre 2 y 12): ");
            numeroFilas = scanner.nextInt();
            if (numeroFilas < 2 || numeroFilas > 12) {
                System.out.println("El número de filas tiene que estar entre 2 y 12.");
            }
        } while (numeroFilas < 2 || numeroFilas > 12);

        do {
            System.out.print("Introduce el número de asientos por fila (entre 4 y 20, y debe ser par): ");
            asientosFilas = scanner.nextInt();
            if (asientosFilas < 4 || asientosFilas > 20 || asientosFilas % 2 != 0) {
                System.out.println("El número de asientos tiene que estar entre 4 y 20 y tiene que ser par.");
            }
        } while (asientosFilas < 4 || asientosFilas > 20 || asientosFilas % 2 != 0);

        scanner.close();

        System.out.println("=== PLANO DEL SALÓN ===");

        int asientosReservados = 0;
        int asientosLibres = 0;
        int mitadAsientos = asientosFilas / 2;

        for (int i = 1; i <= numeroFilas; ++i) {
            System.out.print("Fila " + i + ": ");

            for (int j = 1; j <= asientosFilas; ++j) {
                boolean asientoR = (i == 1) && (j == 1 || j == 2 || j == asientosFilas || j == asientosFilas - 1);

                if (asientoR) {
                    System.out.print("R ");
                    asientosReservados++;
                } else {
                    System.out.print("L ");
                    asientosLibres++;
                }

                if (j == mitadAsientos) {
                    System.out.print("| ");
                }
            }
            System.out.println();
        }

        int capacidadTotal = numeroFilas * asientosFilas;

        System.out.println("=== RESUMEN ===");
        System.out.println("Capacidad total: " + capacidadTotal);
        System.out.println("Asientos reservados: " + asientosReservados);
        System.out.println("Asientos libres: " + asientosLibres);
    }
}