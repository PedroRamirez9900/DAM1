import java.util.Scanner;

public class Actividad1 {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("=== COMO VIENES HOY? ===");
            System.out.println("1. Con mucha energia");
            System.out.println("2. Con sueno");
            System.out.println("3. Con ganas de aprender");
            System.out.println("4. Salir");
            System.out.println("Elige una opcion (1, 2, 3 o 4): ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Perfecto, asi puedes ser mas explotado que nunca!!");
                    break;
                case 2:
                    System.out.println("Bueno, aunque tengas sueno tienes que tener energia, vago!!");
                    break;
                case 3:
                    System.out.println("Me alegro que quieras aprender, pero que pereza!");
                    break;
                case 4:
                    System.out.println("Has elergido salir, chao chao!!");
                    break;
            }
        } while (opcion != 4);

        scanner.close();
    }
}
