import org.junit.jupiter.api.Test;

import Funciones.Utils.palabrasUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class tallerPalabrasTest {
    @Test
    public void cuentaVocalesMinusculas() {
        assertEquals(2, palabrasUtils.contarVocales("Java"));
    }

    @Test
    public void cuentaVocalesMayusculas() {
        assertEquals(5, palabrasUtils.contarVocales("AEIOU"));
    }

    @Test
    public void invierteUnaPalabra() {
        assertEquals("avaJ", palabrasUtils.invertir("Java"));
    }

    @Test
    public void invierteCadenaVacia() {
        assertEquals("", palabrasUtils.invertir(""));
    }
}
