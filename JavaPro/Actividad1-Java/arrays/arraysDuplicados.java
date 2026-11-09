import java.util.Scanner;

public class arraysDuplicados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] noDulicados = new int[10];
        int[] listaNumeros = new int[10];
        int num = 0;
        int unicos = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("Dime el numero " + (i + 1) + " : ");
            num = scanner.nextInt();
            listaNumeros[i] = num;

            boolean existe = false;
            for (int k = 0; k < unicos; k++) {
                if (noDulicados[k] == num) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                noDulicados[unicos] = num;
                unicos++;
            }
        }

        System.out.println("Array original: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(listaNumeros[i] + " ");
        }

        System.out.println();

        System.out.println("Array sin duplicados: ");
        for (int i = 0; i < unicos; i++) {
            System.out.print(noDulicados[i] + " ");
        }

        scanner.close();
    }
}