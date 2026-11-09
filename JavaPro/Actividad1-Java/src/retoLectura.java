import java.util.Scanner;

public class retoLectura {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int paginasAcumuladas = 0;
        int contadorLecturas = 0;
        int lecturasImpares = 0;

        String tituloMasLargo = "";
        int longitudTituloMasLargo = 0;

        do {
            String titulo = "";
            int tituloValido = 0;
            while (tituloValido == 0) {
                System.out.print("Título: ");
                titulo = scanner.nextLine();
                if (titulo.length() >= 1 && titulo.length() <= 60) {
                    tituloValido = 1;
                }
            }

            int paginas = 0;
            int paginasValidas = 0;
            while (paginasValidas == 0) {
                System.out.print("Páginas leídas: ");
                paginas = scanner.nextInt();
                scanner.nextLine();

                if (paginas >= 1 && paginas <= 100) {
                    paginasValidas = 1;
                }
            }

            contadorLecturas++;
            paginasAcumuladas += paginas;

            if (paginas % 2 != 0) {
                lecturasImpares++;
            }

            if (titulo.length() > longitudTituloMasLargo) {
                longitudTituloMasLargo = titulo.length();
                tituloMasLargo = titulo;
            }

            if (paginasAcumuladas < 100) {
                int faltan = 100 - paginasAcumuladas;
                System.out.println("Acumuladas: " + paginasAcumuladas + ". Faltan: " + faltan);
            } else {
                System.out.println("Acumuladas: " + paginasAcumuladas + ". Objetivo conseguido");
            }
        } while (paginasAcumuladas < 100);

        double media = (double) paginasAcumuladas / contadorLecturas;
        int paginasDeMas = paginasAcumuladas - 100;

        System.out.println("Lecturas: " + contadorLecturas);
        System.out.println("Páginas totales: " + paginasAcumuladas);
        System.out.println("Lecturas con páginas impares: " + lecturasImpares);
        System.out.println("Media por lectura: " + media);
        System.out.println("Páginas de más: " + paginasDeMas);
        System.out.println("Título más largo: " + tituloMasLargo);

        scanner.close();
    }
}