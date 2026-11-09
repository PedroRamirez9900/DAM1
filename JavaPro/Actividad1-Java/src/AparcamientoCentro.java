import java.util.Scanner;

public class AparcamientoCentro {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int capacidad = 0;

        do {
            System.out.print("Introduce la capacidad del aparcamiento (entre 1 y 100): ");
            capacidad = scanner.nextInt();

            if (capacidad < 1 || capacidad > 100) {
                System.out.println("Error: La capacidad tiene que estar entre 1 y 100.");
            }

        } while (capacidad < 1 || capacidad > 100);

        int opcion = 0;
        int vehiculosDentro = 0;

        // Contadores para el cierre
        int entradasAceptadas = 0;
        int salidasAceptadas = 0;
        int entradasDenegadas = 0;
        int maximaOcupacion = 0;

        do {
            System.out.println("=== APARCAMIENTO ===");
            System.out.println("1. Entrada de un vehículo");
            System.out.println("2. Salida de un vehículo");
            System.out.println("3. Consultar ocupación");
            System.out.println("4. Cerrar jornada");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    if (vehiculosDentro < capacidad) {
                        vehiculosDentro++;
                        entradasAceptadas++;
                        if (vehiculosDentro > maximaOcupacion) {
                            maximaOcupacion = vehiculosDentro;
                        }
                    } else {
                        System.out.println("Entrada denegada: aparcamiento completo");
                        entradasDenegadas++;
                    }
                    break;

                case 2:
                    if (vehiculosDentro > 0) {
                        vehiculosDentro--;
                        salidasAceptadas++;
                    } else {
                        System.out.println("No hay vehiculos que puedan salir");
                    }
                    break;

                case 3:
                    int plazasLibres = capacidad - vehiculosDentro;
                    int porcentaje = (vehiculosDentro / capacidad) * 100;

                    System.out.println("Plazas ocupadas: " + vehiculosDentro);
                    System.out.println("Plazas libres: " + plazasLibres);
                    System.out.printf("Porcentaje de ocupacion: ", porcentaje);

                    if (vehiculosDentro == 0) {
                        System.out.println("Estado: Vacio");
                    } else if (vehiculosDentro == capacidad) {
                        System.out.println("Estado: Completo");
                    } else {
                        System.out.println("Estado: Plazas disponibles");
                    }
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Error: Por favor, elige una opcion entre 1 y 4.");
                    break;
            }
            System.out.println();
        } while (opcion != 4);

        scanner.close();

        System.out.println("Entradas aceptadas: " + entradasAceptadas);
        System.out.println("Salidas aceptadas: " + salidasAceptadas);
        System.out.println("Entradas denegadas: " + entradasDenegadas);
        System.out.println("Vehículos dentro: " + vehiculosDentro);
        System.out.println("Máxima ocupación: " + maximaOcupacion);
    }
}
