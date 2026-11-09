import java.util.Scanner;

public class matrizTranspuesta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el número de filas (m): ");
        int m = scanner.nextInt();
        System.out.print("Introduce el número de columnas (n): ");
        int n = scanner.nextInt();

        int[][] original = new int[m][n];
        int[][] traspuesta = new int[n][m];

        System.out.println("Dime los valores de la matriz: ");
        for (int i = 0; i < m; i++) {
            for (int k = 0; k < n; k++) {
                System.out.println("Numero (" + i + ")(" + k + ")");
                original[i][k] = scanner.nextInt();
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                traspuesta[j][i] = original[i][j];
            }
        }

        System.out.println("Matriz Original (" + m + "x" + n + "):");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(original[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Matriz Traspuesta (" + n + "x" + m + "):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(traspuesta[i][j] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }

}
