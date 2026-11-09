import java.util.Scanner;

public class matrizIdentidad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("De que tamaño tiene que ser la matriz: ");
        int n = scanner.nextInt();

        int[][] matriz = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n; k++) {
                if (i == k) {
                    matriz[i][k] = 1;
                } else {
                    matriz[i][k] = 0;
                }
            }
        }

        System.out.println("Matriz identidad " + n + " x " + n + ":");
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n; k++) {
                System.out.print(matriz[i][k] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}