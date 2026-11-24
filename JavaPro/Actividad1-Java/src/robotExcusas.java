import java.util.Scanner;

public class robotExcusas {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        venga porfavooooooooooor
        String nombre;
        int minutos = 0;
        int segundosRet = 0;
        int opcion = 0;
        System.out.println("Dime el nombre del robot");
        nombre = scanner.nextLine();
        System.out.println("Cuantos minutos ha llegado tarde?");
        minutos = scanner.nextInt();

        if (minutos < 0) {
            System.out.println("Error, los minutos no pueden ser negativos");
            scanner.close();
            return;

        }

        System.out.println("=== CENTRAL DE EXCUSAS ROBÓTICAS ===");
        System.out.println("1. Un gato ha ocupado mi teclado");
        System.out.println("2. He confundido el cargador con una tostadora");
        System.out.println("3. Me he quedado actualizando el sentido del humor");
        System.out.println("Elige una opción:");
        opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                segundosRet = minutos * 60;
                System.out.println("Mi nombre es " + nombre + " y llego " + minutos + " minutos tarde");
                System.out.println("Losiento, mi gato estaba jugando al fortnite y ha roto mi teclado");
                System.out.println("Eso son " + segundosRet + " segundos de retraso");
                break;
            case 2:
                segundosRet = minutos * 60;
                System.out.println("Mi nombre es " + nombre + " y llego " + minutos + " minutos tarde");
                System.out
                        .println("Perdon, he confundido el cargador con la tostadora y se me estaba quemando la casa");
                System.out.println("Eso son " + segundosRet + " segundos de retraso");
                break;
            case 3:
                segundosRet = minutos * 60;
                System.out.println("Mi nombre es " + nombre + " y llego " + minutos + " minutos tarde");
                System.out.println("Losiento, estaba actualizando mi sentido del humor para poder hacerte reir");
                System.out.println("Eso son " + segundosRet + " segundos de retraso");
                break;
            default:
                System.out.println("Esa excusa no esta en el catalogo");
                break;
        }

        if (minutos <= 5) {
            System.out.println("«Retraso leve: todavía puedes salvar el día.»");
        } else {
            System.err.println("«Activa el modo disculpa y entra de puntillas.»");
        }
        System.out.println("(==^.^==)");
        scanner.close();
    }

}
