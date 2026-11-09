import java.util.Scanner;

public class dibujos {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        int piezas = 0;

        do {
            System.out.println("=== DIBUJADOR DE FIGURAS ===");
            System.out.println("1. Rectángulo relleno");
            System.out.println("2. Triángulo rectángulo");
            System.out.println("3. Pirámide centrada");
            System.out.println("4. Rectángulo hueco");
            System.out.println("5. Salir");
            System.out.println("Elige una opción: ");
            opcion = scanner.nextInt();
            int ancho;
            int altura;

            switch (opcion) {
                case 1:
                    piezas = piezas + 1;
                    System.out.println("1. Rectángulo relleno");
                    System.out.println("Dime el ancho: ");
                    ancho = scanner.nextInt();
                    System.out.println("Dime la altura: ");
                    altura = scanner.nextInt();
                    for (int contAltura = 0; contAltura <= altura; contAltura++) {
                        for (int contAncho = 0; contAncho <= ancho; contAncho++) {
                            System.out.print("* ");
                        }
                        System.out.println("");
                    }
                    break;
                case 2:
                    piezas = piezas + 1;
                    System.out.println("2. Triángulo rectángulo");
                    System.out.println("Dime la altura: ");
                    altura = scanner.nextInt();
                    for (int contAltura = 0; contAltura <= altura; contAltura++) {
                        for (int contAncho = 0; contAncho <= contAltura; contAncho++) {
                            System.out.print("* ");
                        }
                        System.out.println("");
                    }
                    break;
                case 3:
                    piezas = piezas + 1;
                    System.out.println("3. Pirámide centrada");
                    System.out.println("Dime la altura: ");
                    altura = scanner.nextInt();
                    for (int fila = 1; fila <= altura; fila++) {
                        for (int s = 0; s < altura - fila; s++) {
                            System.out.print(" ");
                        }
                        for (int a = 0; a < 2 * fila - 1; a++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;
                case 4:
                    piezas = piezas + 1;
                    System.out.println("4. Rectángulo hueco");
                    System.out.println("Dime el ancho: ");
                    ancho = scanner.nextInt();
                    System.out.println("Dime la altura: ");
                    altura = scanner.nextInt();
                    for (int i = 0; i < altura; i++) {
                        for (int j = 0; j < ancho; j++) {
                            if (i == 0 || i == altura - 1 || j == 0 || j == ancho - 1) {
                                System.out.print("*");
                            } else {
                                System.out.print(" ");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 5:
                    System.out.println("Has elegido salir");
                    break;
                default:
                    System.out.println("Esa opcion no existe");
                    break;

            }
        } while (opcion >= 1 && opcion <= 5);

        System.out.println("El total de figuras ha sido: " + piezas);
        scanner.close();
    }
}
