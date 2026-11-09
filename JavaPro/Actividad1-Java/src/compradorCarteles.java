import java.util.Scanner;

public class compradorCarteles {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        String original = "";

        do {
            System.out.println("Texto original: ");
            original = scanner.nextLine();
        } while (original.length() < 1 || original.length() > 60);

        String nueva = "";

        do {
            System.out.println("Texto nuevo: ");
            nueva = scanner.nextLine();
            if (nueva.length() != original.length()) {
                System.out.println("Error: tienen que tener la misma longitud");
            }
        } while (nueva.length() != original.length());

        int cambios = 0;
        int longitud = original.length();
        for (int i = 0; i < longitud; i++) {
            char cOrig = original.charAt(i);
            char cNueva = nueva.charAt(i);

            if (cOrig != cNueva) {
                cambios++;
                System.out.println("Posición " + (i + 1) +
                        ": [" + cOrig + "]  pasa a [" + cNueva + "]");
            }

        }

        if (cambios == 0) {
            System.out.println("Los carteles son iguales");
        }

        int coinciden = longitud - cambios;
        double porcentaje = (double) coinciden / longitud * 100;

        System.out.println("Cambios: " + cambios);
        System.out.println("Coincidencia: " + porcentaje + " %");

        scanner.close();

    }
}