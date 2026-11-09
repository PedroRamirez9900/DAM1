import java.util.Scanner;

public class cajeroAutomatico {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        int saldo = 100;
        int retirada = 0;
        int totalRetirada = 0;

        System.out.println("Tienes " + saldo + " euros, ¿cuánto quieres retirar? (Pulsa 0 para salir)");
        retirada = scanner.nextInt();

        if (retirada == 0) {
            System.out.println("No has retirado nada.");
            scanner.close();
            return;
        }

        while (retirada != 0 && saldo > 0) {

            if (retirada > saldo) {
                System.out.println(
                        "No puedes retirar " + retirada + " euros porque solo te quedan " + saldo + " euros de saldo.");
                break;
            }

            saldo -= retirada;
            totalRetirada += retirada;
            System.out.println("Te queda de saldo " + saldo + " euros");

            if (saldo > 0) {
                System.out.println("¿Cuánto saldo quieres sacar más? (0 para terminar)");
                retirada = scanner.nextInt();
            }
        }

        System.out.println("En total has retirado " + totalRetirada + " euros.");
        System.out.println("Saldo final en la cuenta: " + saldo + " euros.");

        scanner.close();
    }
}