import java.util.Scanner;

public class BateriasGrabacion {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] cargas = new int[6];
        for (int i = 0; i < cargas.length; i++) {
            do {
                System.out.print("Carga de la batería " + (i + 1) + ": ");
                cargas[i] = entrada.nextInt();
            } while (cargas[i] < 0 || cargas[i] > 100);
        }
        int minimo;
        do {
            System.out.print("Carga mínima (1-100): ");
            minimo = entrada.nextInt();
        } while (minimo < 1 || minimo > 100);
        int aptas = 0;
        for (int i = 0; i < cargas.length; i++) {
            if (cargas[i] >= minimo) {
                aptas++;
                System.out.println("Batería " + (i + 1) + ": " + cargas[i] + "% - apta");
            } else {
                System.out.println("Batería " + (i + 1) + ": " + cargas[i] + "% - recargar");
            }
        }
        System.out.println("Total aptas: " + aptas);
        System.out.println("A recargar: " + (cargas.length - aptas));
        entrada.close();
    }
}
