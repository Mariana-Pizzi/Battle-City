package modelo.entidades;

import modelo.interfaces.Visitor;
import modelo.interfaces.TerrenoStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BalaTest {
    Bala balaY;
    Bala balaX;
    Coordenada coordenada;
    Reloj reloj;
    public class TanquePrueba extends Tanque {
        public TanquePrueba(Coordenada c, int vida) {
            super(c, vida);
        }

        public int getVida(){
            return vida;
        }

        @Override
        public void aceptar(Visitor visitor) {}

        @Override
        public void cambiarDireccion(Direccion direccion) {}

        @Override
        public void mover() {}

        @Override
        public boolean puedeDisparar() {return true;}

        @Override
        public void disparar() {}

        @Override
        public void recibirDano(int dano){
        }

        public boolean estaActivo() {
            return activo;
        }

        @Override
        public boolean permitePasoCon(TerrenoStrategy strategy) {
            return true;
        }
    }

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(10, 2);
        balaY = new Bala(coordenada, Direccion.ARRIBA, 1);
        balaX = new Bala(coordenada, Direccion.DERECHA, 2);
        reloj = new Reloj();
    }

    @Test
    void testBalaDevuelveCoordenadaCorrectas() {
        Coordenada cObtenida = balaY.getCoordenada();
        assertEquals(cObtenida, coordenada);
    }

    @Test
    void testBalaActualizaDeLugarCorrectamenteHaciaDerecha() {
        double posInicial = balaX.getCoordenada().getX();
        reloj.avanzar();
        balaX.actualizar(reloj);
        assertTrue(balaX.getCoordenada().getX() > posInicial);
    }

    @Test
    void testBalaActualizaDeLugarCorrectamenteHaciaArriba() {
        double posInicial = balaY.getCoordenada().getY();
        reloj.avanzar();
        balaY.actualizar(reloj);
        assertTrue(balaY.getCoordenada().getX() > posInicial);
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