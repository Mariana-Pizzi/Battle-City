package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BloqueTest {
    private Coordenada coordenada;
    private Tanque tanque;
    private Bala bala;

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(10, 20);
        tanque = new TanqueTest.TanquePrueba(coordenada, 1);
        bala = new Bala(coordenada, Direccion.ARRIBA, 1, OrigenBala.ENEMIGO);
    }

    @Test
    void testAguaBloqueaPasoATanque() {
        BloqueAgua agua = new BloqueAgua(coordenada);
        assertFalse(agua.permitePasoDe(tanque));
    }

    @Test
    void testAguaDejaPasaABala() {
        BloqueAgua agua = new BloqueAgua(coordenada);
        assertTrue(agua.permitePasoDe(bala));
    }

    @Test
    void testBosqueDejaPasaABala() {
        BloqueBosque bosque = new BloqueBosque(coordenada);
        assertTrue(bosque.permitePasoDe(bala));
    }

    @Test
    void testBosqueDejaPasaATanque() {
        BloqueBosque bosque = new BloqueBosque(coordenada);
        assertTrue(bosque.permitePasoDe(tanque));
    }

    @Test
    void testAceroBloqueaPasoATanque() {
        BloqueAcero acero = new BloqueAcero(coordenada);
        assertFalse(acero.permitePasoDe(tanque));
    }

    @Test
    void testAceroBloqueaPasoABala() {
        BloqueAcero acero = new BloqueAcero(coordenada);
        assertFalse(acero.permitePasoDe(bala));
    }

    @Test
    void testLadrilloBloqueaPasoATanque() {
        BloqueLadrillo ladrillo = new BloqueLadrillo(coordenada);
        assertFalse(ladrillo.permitePasoDe(tanque));
    }

}