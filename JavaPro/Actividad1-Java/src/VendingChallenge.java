import java.util.Scanner;

public class VendingChallenge {

    public static void main(String[] args) {

        final int PrecioAgua = 1;
        final int PrecioRefresco = 2;
        final int PrecioBocata = 3;
        final int OBJETIVO = 150;

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== VENDING CHALLENGE ===");
        System.out.print("Nombre del responsable: ");
        String responsable = scanner.nextLine();

        System.out.println("PRODUCTOS DISPONIBLES");
        System.out.println("1. Agua ........... " + PrecioAgua + " euros");
        System.out.println("2. Refresco ....... " + PrecioRefresco + " euros");
        System.out.println("3. Bocadillo ...... " + PrecioBocata + " euros");

        int recaudacionTotal = 0;
        int mayorRecaudacion = 0;
        int mejorRecreo = 0;

        for (int recreo = 1; recreo <= 5; recreo++) {
            System.out.println("=== RECREO " + recreo + " ===");

            System.out.print("Aguas vendidas: ");
            int aguas = scanner.nextInt();

            System.out.print("Refrescos vendidos: ");
            int refrescos = scanner.nextInt();

            System.out.print("Bocadillos vendidos: ");
            int bocadillos = scanner.nextInt();

            int recaudacionRecreo = (aguas * PrecioAgua) +
                    (refrescos * PrecioRefresco) +
                    (bocadillos * PrecioBocata);

            System.out.println("Recaudación del recreo: " + recaudacionRecreo + " euros");

            recaudacionTotal += recaudacionRecreo;

            if (recaudacionRecreo > mayorRecaudacion) {
                mayorRecaudacion = recaudacionRecreo;
                mejorRecreo = recreo;
            }
        }

        double mediaPorRecreo = (double) recaudacionTotal / 5;

        System.out.println("=== RESULTADOS VENDING CHALLENGE ===");
        System.out.println("Responsable: " + responsable + "");
        System.out.println("Recaudación total: " + recaudacionTotal + " euros");
        System.out.println("Media por recreo: " + mediaPorRecreo + " euros");
        System.out.println("Mejor recreo: " + mejorRecreo + "");

        if (recaudacionTotal >= OBJETIVO) {
            System.out.println("¡OBJETIVO CONSEGUIDO!");
            System.out.println("Has alcanzado o superado los " + OBJETIVO + " euros");
        } else {
            int falta = OBJETIVO - recaudacionTotal;
            System.out.println("OBJETIVO NO ALCANZADO");
            System.out.println("Han faltado " + falta + " euros para conseguir el objetivo de " + OBJETIVO + " euros");
        }

        scanner.close();
    }
}