import java.util.Scanner;

public class ActividadClaseIII {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numeros = 0;

        System.out.print("Dime cuantos numeros quieres introducir: ");
        numeros = scanner.nextInt();
        scanner.nextLine();

        String[] elecciones = new String[numeros];

        for (int i = 0; i < numeros; i++) {
            System.out.print("Introduce el numero " + (i + 1) + " : ");
            elecciones[i] = scanner.nextLine();
        }

        System.out.println("Ya ha introducido " + numeros + " numeros. Estos son los resultados:");

        for (int i = 0; i < numeros; i++) {
            String numStr = elecciones[i];

            int mayor = Character.getNumericValue(numStr.charAt(0));
            int menor = Character.getNumericValue(numStr.charAt(0));

            for (int j = 1; j < numStr.length(); j++) {
                int digito = Character.getNumericValue(numStr.charAt(j));

                if (digito > mayor) {
                    mayor = digito;
                }
                if (digito < menor) {
                    menor = digito;
                }
            }

            System.out.println(numStr + " -> el numero mayor es " + mayor + " y el menor es " + menor);
        }

        scanner.close();
    }
}