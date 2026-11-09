import java.util.Scanner;

public class CatalogoSonidos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sonidos = 0;
        do {
            System.out.print("Número de sonidos (entre 1 y 8): ");
            sonidos = scanner.nextInt();
        } while (sonidos < 1 || sonidos > 8);

        scanner.nextLine();

        String[] nombres = new String[sonidos];

        for (int i = 0; i < sonidos; i++) {
            String entrada;
            do {
                System.out.print("Sonido " + (i + 1) + ": ");
                entrada = scanner.nextLine();
                entrada = entrada.trim();
            } while (entrada.isEmpty() || entrada.length() > 30);

            nombres[i] = entrada;
        }

        String fragmento = "";
        do {
            System.out.print("Fragmento de búsqueda: ");
            fragmento = scanner.nextLine();
            fragmento = fragmento.trim();
        } while (fragmento.length() < 1 || fragmento.length() > 15);

        int coincidencias = 0;
        String fragmentoMinus = fragmento.toLowerCase();

        for (int i = 0; i < sonidos; i++) {
            if (nombres[i].toLowerCase().contains(fragmentoMinus)) {
                System.out.println((i + 1) + ": " + nombres[i]);
                coincidencias++;
            }
        }

        if (coincidencias == 0) {
            System.out.println("No se han encontrado sonidos");
        }
        System.out.println("Coincidencias: " + coincidencias);

        scanner.close();
    }
}