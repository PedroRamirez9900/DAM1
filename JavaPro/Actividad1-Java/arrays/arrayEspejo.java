import java.util.Scanner;

public class arrayEspejo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = 0;
        System.out.println("Dime el tamano de la array: ");
        n = scanner.nextInt();

        int[] original = new int[n];
        int[] espejo = new int[n];

        System.out.println("Di los--- " + n + " numeros: ");

        for (int i = 0; i < n; i++) {
            System.out.println("Numero--- " + (i + 1) + " : ");
            original[i] = scanner.nextInt();
        }

        for (int i = 0; i < n; i++) {
            espejo[i] = original[n - 1 - i];
        }

        System.out.println("Array original: ");
        for (int i = 0; i < n; i++) {
            System.out.println(original[i] + "");
        }
        System.out.println();

        System.out.println("Array espejo: ");
        for (int i = 0; i < n; i++) {
            System.out.println(espejo[i] + "");
        }
        System.out.println();

        scanner.close();
    }
}
