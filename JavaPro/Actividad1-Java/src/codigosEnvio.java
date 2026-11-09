import java.util.Scanner;

public class codigosEnvio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        int generados = 0;
        int correctas = 0;
        int incorrectas = 0;

        do {
            System.out.println("=== CÓDIGOS DE ENVÍO ===");
            System.out.println("1. Generar dígito de control");
            System.out.println("2. Comprobar un envío");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    int codigoGen = 0;
                    do {
                        System.out.print("Introduce el código base (1000 - 999999): ");
                        codigoGen = scanner.nextInt();
                    } while (codigoGen < 1000 || codigoGen > 999999);

                    int sumaGen = 0;
                    int copiaGen = codigoGen;
                    while (copiaGen > 0) {
                        sumaGen += copiaGen % 10;
                        copiaGen /= 10;
                    }
                    int digitoGen = sumaGen % 10;

                    System.out.println(codigoGen + "-" + digitoGen);
                    generados++;
                    break;

                case 2:
                    int codigoComp = 0;
                    do {
                        System.out.print("Introduce el código base (1000 - 999999): ");
                        codigoComp = scanner.nextInt();
                    } while (codigoComp < 1000 || codigoComp > 999999);

                    int digitoEtiqueta = -1;
                    do {
                        System.out.print("Introduce el dígito de la etiqueta (0 - 9): ");
                        digitoEtiqueta = scanner.nextInt();
                    } while (digitoEtiqueta < 0 || digitoEtiqueta > 9);

                    int sumaComp = 0;
                    int copiaComp = codigoComp;
                    while (copiaComp > 0) {
                        sumaComp += copiaComp % 10;
                        copiaComp /= 10;
                    }
                    int digitoEsperado = sumaComp % 10;

                    if (digitoEtiqueta == digitoEsperado) {
                        System.out.println("Etiqueta correcta");
                        correctas++;
                    } else {
                        System.out.println("Error en la etiqueta (debería ser " + digitoEsperado + ")");
                        incorrectas++;
                    }
                    break;

                case 3:
                    System.out.println("\n=== RESUMEN DE SESIÓN ===");
                    System.out.println("Códigos generados: " + generados);
                    System.out.println("Etiquetas comprobadas: " + (correctas + incorrectas));
                    System.out.println(" - Correctas: " + correctas);
                    System.out.println(" - Incorrectas: " + incorrectas);
                    break;

                default:
                    System.out.println("Opción incorrecta.");
                    break;
            }
            System.out.println();
        } while (opcion != 3);

        scanner.close();
    }
}