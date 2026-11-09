import java.util.Scanner;

public class cofreTesoro {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int numeroSecreto = 9875;
        int opcion = 0;

        System.out.println("Adivina el numero secreto para que se abra el cofre");
        opcion = scanner.nextInt();

        do {
            System.out.println("Ese numero no es, prueba con otro que no sea " + opcion);
            System.out.println("Dime otro numero que no sea ese: ");
            opcion = scanner.nextInt();

        } while (opcion != numeroSecreto);

        System.out.println("Enhorabuena, has acertado el numero! si que es " + numeroSecreto);
        scanner.close();
    }
}
