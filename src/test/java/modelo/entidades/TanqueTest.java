package modelo.entidades;

import modelo.interfaces.ControlTanque;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import vistas.sprites.AspectoTanque;

import static org.junit.jupiter.api.Assertions.*;

class TanqueTest {

    TanqueBridge tanque;

    static class ControlPrueba implements ControlTanque {
        @Override
        public void prepararTick(Reloj reloj) {
        }

        @Override
        public void mover(TanqueBridge t) {
            t.getDireccion().mover(t.getCoordenada(), t.getVelocidadPx());
        }

        @Override
        public Bala intentarDisparar(TanqueBridge t) {
            return null;
        }

        @Override
        public void actualizarIA(TanqueBridge t, Reloj reloj) {
        }

        @Override
        public OrigenBala origenBala() {
            return OrigenBala.ENEMIGO;
        }

        @Override
        public void recibirDano(TanqueBridge t, int dano) {
            t.quitarVida(dano);
        }

        @Override
        public void hacerInvulnerable(long ms, Reloj r) {
        }

        @Override
        public void congelar(Reloj r) {
        }
    }

    @BeforeEach
    void setUp() {
        tanque = new TanqueBridge(new Coordenada(10, 5), 3, 2, 1, new ControlPrueba(), AspectoTanque.ENEMIGO_RAPIDO);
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
        assertTrue(tanque.estaActivo());
    }

    @Test
    void testTanqueRecibeDanoYQuedaInactivo(){
        tanque.recibirDano(3);
        assertFalse(tanque.estaActivo());
    }

}