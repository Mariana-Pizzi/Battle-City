package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaseTest {
    private Coordenada coord;
    private Base base;

    @BeforeEach
    void setUp() {
        coord = new Coordenada(290, 590);
        base  = new Base(coord);
    }

    @Nested class EstadoInicial {
        @Test
        @DisplayName("Debe mantener la coordenada pasada por constructor")
        void testDebeMantenerCoordenada() {
            assertEquals(290, base.getCoordenada().getX());
            assertEquals(590, base.getCoordenada().getY());
        }

        @Test
        @DisplayName("Debe tener tamaño 20x20 y usar la constante TAMANO")
        void testDebeTenerTamanoEstatico() {
            assertNotNull(base.getTamano());
            assertEquals(20, base.getTamano().getAncho());
            assertEquals(20, base.getTamano().getLargo());
        }

        @Test
        @DisplayName("Recién creada no debe estar destruida")
        void tesNoDebeEstarDestruidaInicialmente() {
            assertFalse(base.estaDestruida());
        }
    }

    @Test
    @DisplayName("Debe destruirse con el primer impacto")
    void testDebeDestruirseConPrimerImpacto() {
        base.recibirDano(1);
        assertTrue(base.estaDestruida());
    }

}