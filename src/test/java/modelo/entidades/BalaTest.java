package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BalaTest {
    Bala balaY;
    Bala balaX;
    Coordenada coordenada;

    public class TanquePrueba extends Tanque {
        public TanquePrueba(Coordenada c, int vida) {
            super(c, vida);
        }

        public int getVida(){
            return vida;
        }
    }

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(10, 2);
        balaY = new Bala(coordenada, Direccion.ARRIBA, 1);
        balaX = new Bala(coordenada, Direccion.DERECHA, 2);
    }

    @Test
    void testBalaDevuelveCoordenadaCorrectas() {
        Coordenada cObtenida = balaY.getCoordenada();
        assertEquals(cObtenida, coordenada);
    }

    @Test
    void testBalaActualizaDeLugarCorrectamenteEnEjeY() {
        balaY.mover();
        Coordenada cObtenida = balaY.getCoordenada();
        assertTrue(cObtenida.estaEnMismoLugar(new Coordenada(10, -3)));
    }

    @Test
    void testBalaActualizaDeLugarCorrectamenteEnEjeX() {
        balaX.mover();
        Coordenada cObtenida = balaX.getCoordenada();
        assertTrue(cObtenida.estaEnMismoLugar(new Coordenada(15, 2)));
    }

    @Test
    void testBalaHiereEn1ATanque(){
        TanquePrueba tanque = new TanquePrueba(coordenada, 3);
        balaY.herir(tanque);
        assertEquals(2, tanque.getVida());
    }

    @Test
    void testBalaHiereEn2ATanque(){
        TanquePrueba tanque = new TanquePrueba(coordenada, 2);
        balaX.herir(tanque);
        assertEquals(0, tanque.getVida());
    }
}