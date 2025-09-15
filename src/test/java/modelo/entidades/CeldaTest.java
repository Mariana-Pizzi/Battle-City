package modelo.entidades;

import modelo.excepciones.CeldaOcupadaError;
import modelo.excepciones.NumeroInvalidoError;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class CeldaTest {
    private Celda celda;

    @BeforeEach
    void setUp() {
        celda = new Celda(3, 6);
    }

    @Test
    void testDevuelveFilaCorrecta() {
        assertEquals(3, celda.getFila());
    }

    @Test
    void testDevuelveColumnaCorrecta() {
        assertEquals(6, celda.getColumna());
    }

    @Test
    void testCrearCeldaFilaNegativaDebeLanzarError(){
        assertThrows(NumeroInvalidoError.class, () -> new Celda(-1, 8));
    }

    @Test
    void testCrearCeldaColumnaNegativaDebeLanzarError(){
        assertThrows(NumeroInvalidoError.class, () -> new Celda(1, -8));
    }

    @Test
    void testOcuparCeldaLibreDebeOcupadarse() {
       assertDoesNotThrow(() -> celda.ocupar());
    }

    @Test
    void testOcuparCeldaOcupadaDebeLanzarError() {
        celda.ocupar();
        assertThrows(CeldaOcupadaError.class, () -> celda.ocupar());
    }

  
}