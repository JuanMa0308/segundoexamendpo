package examensegundodpo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class Test {

    @Test
    public void testPotenciacionNormal() throws Exception {
        assertEquals(64, Parcial.potenciacion(4, 3));
        assertEquals(9, Parcial.potenciacion(3, 2));
    }

    @Test
    public void testExponenteCero() throws Exception {
        assertEquals(1, Parcial.potenciacion(7, 0));
        assertEquals(1, Parcial.potenciacion(-5, 0));
    }

    @Test
    public void testBaseCero() throws Exception {
        assertEquals(0, Parcial.potenciacion(0, 3));
    }

    @Test
    public void testCeroElevadoACero() {
        Exception e = assertThrows(Exception.class, () -> {
            Parcial.potenciacion(0, 0);
        });
        assertEquals("No se puede elevar 0 a la 0", e.getMessage());
    }

    @Test
    public void testExponenteNegativo() {
        Exception e = assertThrows(Exception.class, () -> {
            Parcial.potenciacion(2, -1);
        });
        assertEquals("No se puede elevar a un numero negativo", e.getMessage());
    }

    @Test
    public void testOverflow() {
        Exception e = assertThrows(Exception.class, () -> {
            Parcial.potenciacion(2, 31);
        });
        assertEquals("El total excede la capacidad", e.getMessage());
    }

    @Test
    public void testOverflowGrande() {
        Exception e = assertThrows(Exception.class, () -> {
            Parcial.potenciacion(Integer.MAX_VALUE, 2);
        });
        assertEquals("El total excede la capacidad", e.getMessage());
    }
}