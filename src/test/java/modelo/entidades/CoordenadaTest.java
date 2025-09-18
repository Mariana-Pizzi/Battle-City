package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordenadaTest {
    private Coordenada coordenada;

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(10, 10);
    }

    @Test
    void testTrasladarConEnteroDebeSumarComponentesCorrectamente() {
        coordenada.trasladar(new Coordenada(1, 0), 5);
        assertEquals(15.0, coordenada.getX());
    }

    @Test
    void testTrasladarConDoubleDebeSumarComponentesCorrectamente() {
        coordenada.trasladar(new Coordenada(0, 1), 2.5);
        assertEquals(12.5, coordenada.getY());
    }
}