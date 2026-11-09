import java.util.Scanner;

public class ComandasZumos {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] sabores = { "naranja", "manzana", "piña", "mango" };
        int[] contadores = { 0, 0, 0, 0 };
        String[] partes;
        boolean errorComanda;

        do {
            System.out.print("Comanda: ");
            String linea = s.nextLine();

            if (linea.trim().isEmpty()) {
                int m = 0;
                do {
                    System.out.println(sabores[m] + ": 0");
                    m++;
                } while (m < sabores.length);
                System.out.println("Vasos validos: 0");
                System.out.println("Pedidos rechazados: 1");
                s.close();
                return;
            }

            partes = linea.split(";");

            boolean soloSep = true;
            int k = 0;
            do {
                if (!partes[k].trim().isEmpty()) {
                    soloSep = false;
                    break;
                }
                k++;
            } while (k < partes.length);

            errorComanda = soloSep || partes.length > 12;

        } while (errorComanda);

        int validos = 0;
        int rechazados = 0;
        int i = 0;

        do {
            String campo = partes[i].trim();
            boolean encontrado = false;

            if (!campo.isEmpty()) {
                int j = 0;
                do {
                    if (campo.equalsIgnoreCase(sabores[j])) {
                        contadores[j]++;
                        validos++;
                        encontrado = true;
                        break;
                    }
                    j++;
                } while (j < sabores.length);
            }

            if (!encontrado) {
                System.out.println("Pedido " + (i + 1) + ": Pedido no valido");
                rechazados++;
            }

            i++;
        } while (i < partes.length);

        int m = 0;
        do {
            System.out.println(sabores[m] + ": " + contadores[m]);
            m++;
        } while (m < sabores.length);

        System.out.println("Vasos validos: " + validos);
        System.out.println("Pedidos rechazados: " + rechazados);

        s.close();
    }
}
