import java.util.Scanner;

public class controlEnvasado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalPaquetes = 0;
        int correctos = 0;
        int falta = 0;
        int exceso = 0;
        int rachaActual = 0;
        int maxRacha = 0;
        int peso;

        do {
            System.out.print("Introduce el peso del paquete (0 para terminar): ");
            peso = scanner.nextInt();

            if (peso < 0) {
                System.out.println("Aviso: El peso no puede ser negativo. Introduce un valor válido.");
                continue;
            }

            if (peso != 0) {
                totalPaquetes++;

                if (peso >= 495 && peso <= 505) {
                    System.out.println("Peso correcto");
                    correctos++;
                    rachaActual = 0;
                } else {
                    if (peso < 495) {
                        System.out.println("Falta producto");
                        falta++;
                    } else {
                        System.out.println("Exceso de producto");
                        exceso++;
                    }

                    rachaActual++;

                    if (rachaActual > maxRacha) {
                        maxRacha = rachaActual;
                    }

                    if (rachaActual == 3) {
                        System.out.println("Revisar el dosificador");
                    }
                }
                System.out.println();
            }
        } while (peso != 0);

        System.out.println();
        if (totalPaquetes == 0) {
            System.out.println("No se han revisado paquetes");
        } else {
            double porcentajeCorrecto = (double) correctos / totalPaquetes * 100.0;

            System.out.println("Paquetes revisados: " + totalPaquetes);
            System.out.println("Correctos: " + correctos);
            System.out.println("Con falta: " + falta);
            System.out.println("Con exceso: " + exceso);
            System.out.println("Porcentaje correcto: " + porcentajeCorrecto);
            System.out.println("Mayor racha de incidencias: " + maxRacha);
        }

        scanner.close();
    }
}