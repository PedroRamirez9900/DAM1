import org.junit.jupiter.api.Test;

import Funciones.Utils.UtilsPlanetario;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OperacionesTest {
    @Test
    void menorDeSeisNoEntra() {
        assertFalse(UtilsPlanetario.puedeEntrar(5, true));

    }

    @Test
    void menorAcompanadoEntra() {
        assertTrue(UtilsPlanetario.puedeEntrar(6, true));
    }

    @Test
    void menorSinAcompananteNoEntra() {
        assertFalse(UtilsPlanetario.puedeEntrar(13, false));
    }

    @Test
    void desdeCatorceEntraSolo() {
        assertTrue(UtilsPlanetario.puedeEntrar(14, false));
    }

    @Test
    void tarifaJuvenil() {
        assertEquals(500, UtilsPlanetario.precioEntrada(17));
    }

    @Test
    void tarifaAdulto() {
        assertEquals(900, UtilsPlanetario.precioEntrada(18));
    }

    @Test
    void tarifaMayores() {
        assertEquals(600, UtilsPlanetario.precioEntrada(65));
    }

    @Test
    void edadInvalida() {
        assertEquals(-1, UtilsPlanetario.precioEntrada(121));
    }
}