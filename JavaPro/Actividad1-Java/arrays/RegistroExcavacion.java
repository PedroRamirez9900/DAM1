import java.util.Scanner;

public class RegistroExcavacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int filas = 0;
        int columnas = 0;
        int codigo = 0;

        do {
            System.out.println("Dime el numero de filas (entre 2 y 5): ");
            filas = scanner.nextInt();
            if (filas < 2 || filas > 5) {
                System.out.println("Error: las filas tienen que estar entre 2 y 5");
            }
        } while (filas < 2 || filas > 5);

        do {
            System.out.println("Dime el numero de columnas (entre 2 y 5): ");
            columnas = scanner.nextInt();
            if (columnas < 2 || columnas > 5) {
                System.out.println("Error: las columnas tienen que estar entre 2 y 5");
            }
        } while (columnas < 2 || columnas > 5);

        int[][] cuadro = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int k = 0; k < columnas; k++) {
                do {
                    System.out.println("Casilla (" + (i + 1) + " , " + (k + 1) + "): ");
                    codigo = scanner.nextInt();
                } while (codigo < 0 || codigo > 3);
                cuadro[i][k] = codigo;
            }
        }

        System.out.println("Cuadricula -> ");
        for (int i = 0; i < cuadro.length; i++) {
            for (int k = 0; k < cuadro.length; k++) {
                System.out.print(cuadro[i][k]);
                if (k < cuadro[k].length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        int vacias = 0;
        int ceramica = 0;
        int metal = 0;
        int hueso = 0;

        for (int i = 0; i < cuadro.length; i++) {
            for (int j = 0; j < cuadro[i].length; j++) {
                if (cuadro[i][j] == 0) {
                    vacias++;
                } else if (cuadro[i][j] == 1) {
                    ceramica++;
                } else if (cuadro[i][j] == 2) {
                    metal++;
                } else {
                    hueso++;
                }
            }
        }

        int encontrado = ceramica + metal + hueso;
        int total = filas * columnas;
        double porcentaje = encontrado * 100.0 / total;

        System.out.println("Vacias: " + vacias);
        System.out.println("Ceramica: " + ceramica);
        System.out.println("Metal: " + metal);
        System.out.println("Hueso: " + hueso);
        System.out.println("Casillas con objetos: " + encontrado);
        System.out.printf("Porcentaje con objetos: %" + porcentaje);

        scanner.close();
    }
}
