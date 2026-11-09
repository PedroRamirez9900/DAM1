import java.util.Scanner;

public class mezclaArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] array1 = new int[5];
        int[] array2 = new int[5];
        int[] array3 = new int[10];

        System.out.println("Dime 5 numeros para el primer array: ");
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            array1[i] = scanner.nextInt();
        }

        System.out.println("Dime 5 numeros para el segundo array: ");
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            array2[i] = scanner.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            array3[2 * i] = array1[i];
            array3[2 * i + 1] = array2[i];
        }

        System.out.print("Array 3: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(array3[i] + " ");
        }

        scanner.close();
    }
}