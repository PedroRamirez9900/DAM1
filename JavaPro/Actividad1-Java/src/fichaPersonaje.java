import java.util.Scanner;

public class fichaPersonaje {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Archivo modificado");
        System.out.println("Archivo modihktrsokgowicado 2");

        int puntos = 0;
        int energiaTotal = 0;
        String tipo = "";
        int opcion;
        String nombre;
        System.out.println("Dime el nombre de tu personaje: ");
        nombre = scanner.nextLine();
        int edad;
        System.out.println("Dime la edad de tu personaje: ");
        edad = scanner.nextInt();

        do {

            System.out.println("=== ELIGE TU PERSONAJE ===");
            System.out.println("1. Guerrero");
            System.out.println("2. Mago");
            System.out.println("3. Explorador");
            System.out.println("Elige una opción:");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    tipo = "Guerrero";
                    break;
                case 2:
                    tipo = "Mago";
                    break;
                case 3:
                    tipo = "Explorador";
                    break;

                default:
                    System.out.println("Esa opción no existe. Elige 1, 2 o 3.");
                    break;
            }

        } while (opcion < 1 || opcion > 3);

        System.out.println("=== ENTRENAMIENTO ===");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Puntos del entrenamiento " + i + " :");
            puntos = scanner.nextInt();
            energiaTotal += puntos;
        }

        System.out.println("=== FICHA DEL PERSONAJE ===");
        System.out.println("Nombre :" + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Tipo: " + tipo);
        System.out.println("Energia: " + energiaTotal);
        scanner.close();
    }

}