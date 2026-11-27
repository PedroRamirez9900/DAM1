import java.util.Scanner;

public class RinconesArnau {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int filas = 0;
        int columna = 0;
        int[][] matriz;

        do {
            System.out.println("Dime el numero de filas (entre 3 y 6): ");
            filas = entrada.nextInt();
            if (filas < 3 || filas > 6) {
                System.out.println("Error: Las filas tiene que estar entre 3 y 6");
            }

        } while (filas < 3 || filas > 6);

        do {
            System.out.println("Dime el numero de columnas (entre 3 y 6): ");
            columna = entrada.nextInt();
            if (columna < 3 || columna > 6) {
                System.out.println("Error: Las columna tiene que estar entre 3 y 6");
            }

        } while (columna < 3 || columna > 6);

        matriz = new int[filas][columna];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columna; j++) {
                System.out.println("Dime el numero de colombo " + i + " mas " + j);
                matriz[i][j] = entrada.nextInt();
            }
        }

        entrada.close();
    }
}
