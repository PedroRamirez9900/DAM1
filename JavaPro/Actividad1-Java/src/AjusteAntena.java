import java.util.Scanner;

public class AjusteAntena {

    public static void main(String[] args) {
        System.out.println("Soy colombo");
        Scanner scanner = new Scanner(System.in);

        int lecturas = 0;

        do {
            System.out.println("Cuantas lecturas se van a tomar? (entre 2 y 20): ");
            lecturas = scanner.nextInt();
            if (lecturas < 2 || lecturas > 20) {
                System.out.println("Error: las lecturas tienen que estar entre 2 y 20");
            }
        } while (lecturas < 2 || lecturas > 20);

        int senal = 0;
        int lecturaAnterior = 0;
        int subidas = 0;
        int bajadas = 0;
        int igualdades = 0;
        int senalmayorinicio = 0;
        int senalmenorfin = 0;
        int mayorSubida = 0;

        for (int i = 1; i <= lecturas; i++) {
            do {
                System.out.println("Dime la señal de cada lectura " + i + " (entre 0 y 100): ");
                senal = scanner.nextInt();
                if (senal < 0 || senal > 100) {
                    System.out.println("Error: la señal tiene que estar entre 0 y 100");
                }
            } while (senal < 0 || senal > 100);

            if (i > 1) {
                int diferencia = senal - lecturaAnterior;

                if (diferencia > 0) {
                    subidas++;
                    System.out.println("La diferencia que sube es: " + diferencia);
                    if (diferencia > mayorSubida) {
                        mayorSubida = diferencia;
                        senalmayorinicio = i - 1;
                        senalmenorfin = i;

                    }

                } else if (diferencia < 0) {
                    bajadas++;
                    System.out.println("La diferencia que baja es: " + diferencia * -1);
                } else if (diferencia == 0) {
                    igualdades++;
                    System.out.println("La diferencia es 0");
                }
            }
            lecturaAnterior = senal;

        }

        System.out.println("El numero total de subidas es de: " + subidas);
        System.out.println("El numero total de bajadas es de: " + bajadas);
        System.out.println("El numero total de igualdades es: " + igualdades);

        if (subidas > 0) {
            System.out.println("La mayor subida es: " + mayorSubida + " , entre las lecturas "
                    + senalmayorinicio + " y " + senalmenorfin);
        } else {
            System.out.println("No hay subidas");
        }

        scanner.close();
    }
}
