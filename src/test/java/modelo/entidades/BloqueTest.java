package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import modelo.entidades.TanqueTest;

import static org.junit.jupiter.api.Assertions.*;

class BloqueTest {
    private Coordenada coordenada;
    private Tanque tanque;
    private Bala bala;

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(10, 20);
        tanque = new TanqueTest.TanquePrueba(coordenada, 1);
        bala = new Bala(coordenada, Direccion.ARRIBA, 1);
    }

    @Test
    void testAguaBloqueaPasoATanque() {
        BloqueAgua agua = new BloqueAgua(coordenada);
        assertTrue(agua.bloqueaPasoDe(tanque));
    }

    @Test
    void testAguaDejaPasaABala() {
        BloqueAgua agua = new BloqueAgua(coordenada);
        assertFalse(agua.bloqueaPasoDe(bala));
    }

    @Test
    void testBosqueDejaPasaABala() {
        BloqueBosque bosque = new BloqueBosque(coordenada);
        assertFalse(bosque.bloqueaPasoDe(bala));
    }

    @Test
    void testBosqueDejaPasaATanque() {
        BloqueBosque bosque = new BloqueBosque(coordenada);
        assertFalse(bosque.bloqueaPasoDe(tanque));
    }

    @Test
    void testAceroBloqueaPasoATanque() {
        BloqueAcero acero = new BloqueAcero(coordenada);
        assertTrue(acero.bloqueaPasoDe(tanque));
    }

    @Test
    void testAceroBloqueaPasoABala() {
        BloqueAcero acero = new BloqueAcero(coordenada);
        assertTrue(acero.bloqueaPasoDe(bala));
    }

    @Test
    void testLadrilloBloqueaPasoATanque() {
        BloqueLadrillo ladrillo = new BloqueLadrillo(coordenada);
        assertTrue(ladrillo.bloqueaPasoDe(tanque));
    }

    @Test
    void testLadrilloDejaPasarATanqueLuegoDeDestruirse() {
        BloqueLadrillo ladrillo = new BloqueLadrillo(coordenada);
        ladrillo.recibirDano(3);
        assertFalse(ladrillo.bloqueaPasoDe(tanque));
    }

}