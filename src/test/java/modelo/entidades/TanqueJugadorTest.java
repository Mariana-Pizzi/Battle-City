package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TanqueJugadorTest {
    private TanqueJugador tanque;
    private Coordenada coord;

    @BeforeEach
    void setUp() {
        coord = new Coordenada(0, 0);
        tanque = new TanqueJugador(coord);
    }

    @Test
    void testTanquePuedeDisparar() {
        assertTrue(tanque.puedeDisparar());
    }

    @DisplayName("sola puede haber una bala activa, por lo que si dispara no deberia volver a poder hacerlo")
    @Test
    void testTanqueNoPuedeDisparar() {
        tanque.disparar();
        assertFalse(tanque.puedeDisparar());
    }

    //falta power ups (uno es que no recibe daño)
    //falta congelar por bala aliada
}