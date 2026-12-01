import org.junit.jupiter.api.Test;

import Funciones.Utils.UtilsEmisora;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmisoraTest {

    @Test
    void cuentaDuracionIgualAlLimite() {
        assertEquals(1, UtilsEmisora.contarLargos(new int[] { 60, 10 }, 60), 1);
    }

    @Test
    void cuentaLaUltimaPosicion() {
        assertEquals(1, UtilsEmisora.contarLargos(new int[] { 10, 20, 90 }, 60), 1);
    }

    @Test
    void arrayVacioNoTieneAudiosLargos() {
        assertEquals(0, UtilsEmisora.contarLargos(new int[] {}, 60), 0);
    }

    @Test
    void mediaDeArrayVacio() {
        assertEquals(0.0, UtilsEmisora.mediaDuracion(new int[] {}), 0.0001);
    }

    @Test
    void mediaConDecimales() {
        assertEquals(10.5, UtilsEmisora.mediaDuracion(new int[] { 10, 11 }), 0.0001);
    }

    @Test
    void copiaLosValores() {
        int[] original = { 20, 40 };
        int[] copia = UtilsEmisora.copiarDuraciones(original);

        assertArrayEquals(original, copia);
        assertNotSame(original, copia);
    }

    @Test
    void cambiarLaCopiaNoCambiaElOriginal() {
        int[] original = { 20, 40 };
        int[] copia = UtilsEmisora.copiarDuraciones(original);
        assertArrayEquals(original, copia);
        assertNotSame(original, copia);
        copia[0] = 99;
        assertArrayEquals(new int[] { 20, 40 }, original);
    }

    @Test
    void copiaUnArrayVacio() {
        int[] original = { 20, 40 };
        int[] copia = UtilsEmisora.copiarDuraciones(original);
        assertArrayEquals(UtilsEmisora.copiarDuraciones(original), copia);
        assertNotSame(original, copia);
    }

}
