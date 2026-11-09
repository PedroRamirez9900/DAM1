import java.util.Scanner;

public class SemanaInvernadero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nombre = "";
        double temReferencia = 0;
        int diasTotal = 7;
        double temp = 0;

        do {
            System.out.println("Dime el nombre del invernadero, tiene que tener entre 1 y 40 caracteres: ");
            nombre = scanner.nextLine();
            if (nombre.length() < 1 || nombre.length() > 40) {
                System.out.println("Error: los caracteres tienen que estar dentro del rango");
            }
        } while (nombre.length() < 1 || nombre.length() > 40);

        do {
            System.out.println("Dime la temperatura entre 0 y 30:");
            temReferencia = scanner.nextInt();
            if (temReferencia < 0 || temReferencia > 30) {
                System.out.println("Error: la temperatura tiene que estar entre 0 y 30");
            }
        } while (temReferencia < 0 || temReferencia > 30);

        double suma = 0;
        double maxima = 0;
        double minima = 0;
        int diasBajoReferencia = 0;
        int diaMaxima = 1;

        for (int i = 1; i <= diasTotal; i++) {
            do {
                System.out.println("Dime la temperatura del dia " + i + " (entre -10 y 50):");
                temp = scanner.nextDouble();

                if (temp < -10 || temp > 50) {
                    System.out.println("Error: la temperatura tiene que estar dentro del intervalo");
                }
            } while (temp < -10 || temp > 50);

            suma += temp;

            if (i == 1) {
                maxima = temp;
                minima = temp;
                diaMaxima = 1;
            } else {
                if (temp > maxima) {
                    maxima = temp;
                    diaMaxima = i;
                }
                if (temp < minima) {
                    minima = temp;
                }
            }

            if (temp < temReferencia) {
                diasBajoReferencia++;

            }
        }
        scanner.close();

        double media = suma / diasTotal;

        System.out.println("--- INFORME SEMANAL ---");
        System.out.println("Invernadero: " + nombre);
        System.out.println("Máxima: " + maxima);
        System.out.println("Mínima: " + minima);
        System.out.println("Media semanal: " + media);
        System.out.println("Días por debajo de la referencia: " + diasBajoReferencia);
        System.out.println("Primer día con temperatura máxima: " + diaMaxima);
    }
}
