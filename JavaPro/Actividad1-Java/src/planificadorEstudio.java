import java.util.Scanner;

public class planificadorEstudio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int minutos = 0;
        int totalSesiones = 0;
        int totalMinEstudio = 0;
        int totalDescanso = 0;
        int tiempoActual = 0;

        do {
            System.out.println("Dime los minutos totales (entre 1 y 240):");
            minutos = scanner.nextInt();
            if (minutos < 1 || minutos > 240) {
                System.out.println("Error: tienen que estar entre 1 y 240");
            }
        } while (minutos < 1 || minutos > 240);

        while (tiempoActual + 25 <= minutos) {
            totalSesiones++;
            int inicioSesion = tiempoActual;
            int finSesion = tiempoActual + 25;

            System.out.println("Sesión " + totalSesiones + ": del minuto " + inicioSesion + " al " + finSesion);

            totalMinEstudio += 25;
            tiempoActual += 25;

            if (tiempoActual + 5 <= minutos) {
                tiempoActual += 5;
                totalDescanso += 5;
                System.out.println("Descanso de 5 minutos (hasta el minuto " + tiempoActual + ")");
            }
        }

        int minutosSinUtilizar = minutos - tiempoActual;

        System.out.println("Resumen Final");
        System.out.println("Sesiones realizadas: " + totalSesiones);
        System.out.println("Minutos de estudio: " + totalMinEstudio);
        System.out.println("Minutos de descanso: " + totalDescanso);
        System.out.println("Minutos sin utilizar: " + minutosSinUtilizar);

        scanner.close();
    }
}