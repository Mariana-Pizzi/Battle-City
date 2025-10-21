package modelo.entidades;

import modelo.interfaces.ControlTanque;
import modelo.interfaces.Visitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import vistas.sprites.AspectoTanque;

import static org.junit.jupiter.api.Assertions.*;

class BalaTest {
    Bala balaY;
    Bala balaX;
    Coordenada coordenada;
    Reloj reloj;

    static class ControlTest implements ControlTanque {
        @Override public void prepararTick(Reloj reloj) {}
        @Override public void mover(TanqueBridge t) {}
        @Override public Bala intentarDisparar(TanqueBridge t) { return null; }
        @Override public void actualizarIA(TanqueBridge t, Reloj reloj) {}
        @Override public OrigenBala origenBala() { return OrigenBala.ENEMIGO; }
        @Override public void recibirDano(TanqueBridge t, int dano) { t.quitarVida(dano); }
        @Override public void hacerInvulnerable(long ms, Reloj r) {}
        @Override public void congelar(Reloj r) {}
    }

    private TanqueBridge nuevoTanque(int vida) {
        return new TanqueBridge(coordenada, vida, 2, 1, new ControlTest(), AspectoTanque.ENEMIGO_REGULAR);
    }

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(10, 2);
        balaY = new Bala(new Coordenada(coordenada.getX(), coordenada.getY()),
                Direccion.ARRIBA, 1, OrigenBala.ENEMIGO);
        balaX = new Bala(new Coordenada(coordenada.getX(), coordenada.getY()),
                Direccion.DERECHA, 2, OrigenBala.ENEMIGO);
        reloj = new Reloj();
    }

    @Test
    void testBalaDevuelveCoordenadaCorrectas() {
        Coordenada cObtenida = balaY.getCoordenada();
        assertTrue(cObtenida.estaEnMismoLugar(coordenada));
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
    void testBalaHiereEn1ATanquePermaneceActivoConVidaMayorA1(){
        TanqueBridge tanque = nuevoTanque(3);
        assertTrue(tanque.estaActivo());
        balaY.herir(tanque);
        assertTrue(tanque.estaActivo());
    }

    @Test
    void testBalaHiereEn2ATanqueQuedaInactivoCuandoSeAgotaLaVida(){
        TanqueBridge tanque = nuevoTanque(2);
        assertTrue(tanque.estaActivo());
        balaX.herir(tanque);
        assertFalse(tanque.estaActivo());
    }

}