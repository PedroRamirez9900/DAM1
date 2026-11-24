import java.util.Scanner;

public class galletasEspaciales {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        colombo

        System.out.print("Número de tripulantes: ");
        int tripulantes = scanner.nextInt();

        System.out.print("Total de galletas: ");
        int galletas = scanner.nextInt();

        System.out.print("Capacidad de cada caja: ");
        int capacidadCaja = scanner.nextInt();

        if (tripulantes < 1 || tripulantes > 20 || galletas < 0 || galletas > 1000 || capacidadCaja < 1
                || capacidadCaja > 50) {
            System.out.println("Datos no válidos. Revisa las provisiones.");
        } else {
            int galletasPorTripulante = galletas / tripulantes;
            int galletasSobrantes = galletas % tripulantes;

            int cajasNecesarias = 0;
            if (galletas > 0) {
                cajasNecesarias = galletas / capacidadCaja;
                if (galletas % capacidadCaja != 0) {
                    cajasNecesarias++;
                }
            }

            int huecosLibres = (cajasNecesarias * capacidadCaja) - galletas;

            System.out.println("Galletas por tripulante: " + galletasPorTripulante);
            System.out.println("Galletas sobrantes: " + galletasSobrantes);
            System.out.println("Cajas necesarias: " + cajasNecesarias);
            System.out.println("Huecos libres en las cajas: " + huecosLibres);

            if (galletasSobrantes == 0) {
                System.out.println("Reparto perfecto: paz en la galaxia.");
            } else {
                System.out.println("Las galletas sobrantes quedan para el capitán.");
            }

            if (galletasPorTripulante == 0) {
                System.out.println("Alerta: no hay una galleta para cada tripulante.");
            }
        }

        scanner.close();
    }
}
