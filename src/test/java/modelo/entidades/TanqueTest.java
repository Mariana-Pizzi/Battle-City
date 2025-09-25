package modelo.entidades;

import modelo.interfaces.Visitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TanqueTest {

    TanquePrueba tanque;

    public static class TanquePrueba extends Tanque{
        public TanquePrueba(Coordenada c, int vida) {
            super(c, vida);
        }

        public boolean getActivo(){
            return activo;
        }
        public int getVida(){
            return vida;
        }

        @Override
        public void aceptar(Visitor visitor){}

        @Override
        public Bala crearBala() {
            return null;
        }
    }

    @BeforeEach
    void setUp() {
        tanque = new TanquePrueba(new Coordenada(10, 5), 3);
    }

    @Test
    void testTanqueSeMueveHaciaArriba() {
        tanque.cambiarDireccion(Direccion.ARRIBA);
        tanque.mover();
        Coordenada c = tanque.getCoordenada();
        assertTrue(c.estaEnMismoLugar(new Coordenada(10, 3)));
    }

    @Test
    void testTanqueSeMueveHaciaArribaYLuegoHaciaAbajo() {
        tanque.cambiarDireccion(Direccion.ARRIBA);
        tanque.cambiarDireccion(Direccion.ABAJO);
        Coordenada c = tanque.getCoordenada();
        assertTrue(c.estaEnMismoLugar(new Coordenada(10, 5)));
    }

    @Test
    void testTanqueRecibeDanoPeroNoMuere(){
        tanque.recibirDano(2);
        assertTrue(tanque.getActivo());
    }

    @Test
    void testTanqueRecibeDanoYQuedaInactivo(){
        tanque.recibirDano(3);
        assertFalse(tanque.getActivo());
    }

}