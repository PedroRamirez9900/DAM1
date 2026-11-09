import java.util.Scanner;

public class SubastaIlustraciones {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] titulos = { "Bosque", "Faro", "Cometa", "Ciudad" };
        int[] ofertas = { 0, 0, 0, 0 };

        int ofertasAceptadas = 0;
        int ofertasRechazadas = 0;
        int opcion = 0;

        do {
            System.out.println("Opcion: ");
            System.out.println("1. Presentar una oferta\r\n" +
                    "2. Consultar las ofertas\r\n" +
                    "3. Cerrar la subasta");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    int numObra = 0;
                    do {
                        System.out.print("Obras: 1 Bosque, 2 Faro, 3 Cometa, 4 Ciudad: ");
                        numObra = scanner.nextInt();
                    } while (numObra < 1 || numObra > 4);

                    int indice = numObra - 1;

                    int oferta = 0;
                    do {
                        System.out.print("Oferta: ");
                        oferta = scanner.nextInt();
                    } while (oferta < 1 || oferta > 1000);

                    if (oferta > ofertas[indice]) {
                        ofertas[indice] = oferta;
                        ofertasAceptadas++;
                        System.out.println("Oferta aceptada");
                    } else {
                        ofertasRechazadas++;
                        System.out.println("Oferta rechazada");
                    }
                    break;

                case 2:
                    for (int i = 0; i < titulos.length; i++) {
                        if (ofertas[i] == 0) {
                            System.out.println((i + 1) + " " + titulos[i] + ": Sin ofertas");
                        } else {
                            System.out.println((i + 1) + " " + titulos[i] + ": " + ofertas[i] + " euros");
                        }
                    }
                    break;

                case 3:
                    for (int i = 0; i < titulos.length; i++) {
                        if (ofertas[i] == 0) {
                            System.out.println((i + 1) + " " + titulos[i] + ": Sin ofertas");
                        } else {
                            System.out.println((i + 1) + " " + titulos[i] + ": " + ofertas[i] + " euros");
                        }
                    }

                    System.out.println("Ofertas aceptadas: " + ofertasAceptadas);
                    System.out.println("Ofertas rechazadas: " + ofertasRechazadas);

                    int totalSumado = 0;
                    for (int ofertaActual : ofertas) {
                        totalSumado += ofertaActual;
                    }
                    System.out.println("Total de mejores ofertas: " + totalSumado + " euros");
                    if (ofertasAceptadas == 0) {
                        System.out.println("No se han recibido ofertas válidas");
                    } else {
                        int maxOferta = -1;
                        int posMax = 0;
                        for (int i = 0; i < ofertas.length; i++) {
                            if (ofertas[i] > maxOferta) {
                                maxOferta = ofertas[i];
                                posMax = i;
                            }
                        }
                        System.out.println("Mayor oferta: " + titulos[posMax] + " - " + maxOferta + " euros");
                    }
                    break;

                default:
                    System.out.println("Error: Esta opcion no existe");
                    break;
            }

        } while (opcion != 3);

        scanner.close();
    }
}
