package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TanqueJugadorTest {
    private TanqueBridge j1;
    private TanqueBridge j2;
    private Coordenada coord;
    private Tablero tablero;
    private RelojControlable reloj;

    static final class RelojControlable extends Reloj {
        private long ahoraNanos;
        private double ultimoDeltaMs;

        RelojControlable(long inicioNanos) {
            this.ahoraNanos = inicioNanos;
            this.ultimoDeltaMs = 0.0;
        }

        void avanzarMs(long ms) {
            if (ms < 0) ms = 0;
            this.ahoraNanos += ms * 1_000_000L;
            this.ultimoDeltaMs = ms;
        }

        @Override public double milisDesdeUltimoAvance() { return ultimoDeltaMs; }
        @Override public long tiempoActualNanos() { return ahoraNanos; }
    }

    private Bala crearBala() {
        return new Bala(coord, Direccion.DERECHA, 1, OrigenBala.ENEMIGO);
    }

    @BeforeEach
    void setUp() {
        coord = new Coordenada(100, 100);
        j1 = new TanqueJugadorFactory().crear(coord);
        j2 = new TanqueJugadorFactory().crear(coord);
        tablero = new Tablero();
        reloj = new RelojControlable(1_000_000_000L);
    }

    @Test
    void testTanquePuedeDisparar() {
        assertTrue(j1.puedeDisparar());
    }

    @DisplayName("sola puede haber una bala activa, por lo que si dispara no deberia volver a poder hacerlo")
    @Test
    void testTanqueNoPuedeDisparar() {
        j1.disparar();
        assertFalse(j1.puedeDisparar());
    }

    @Test
    @DisplayName("Bala de jugador congela a otro jugador (no puede moverse, pero sí disparar)")
    void testJugadorQuedaCongeladoAlRecibirDisparoDeOtroJugador() {

        tablero.colocar(j1);
        tablero.colocar(j2);

        j2.disparar();

        tablero.actualizar(reloj);
        Coordenada antes = new Coordenada(j1.getCoordenada().getX(), j1.getCoordenada().getY());
        j1.cambiarDireccion(Direccion.DERECHA);
        j1.mover();

        assertEquals(antes.getX(), j1.getCoordenada().getX());
        assertEquals(antes.getY(), j1.getCoordenada().getY());

        assertNotNull(j1.disparar());
    }

    @Test
    @DisplayName("Jugador se descongela automáticamente al pasar el tiempo de congelación")
    void testJugadorSeDescongelaTrasPasarElTiempo() {
        tablero.colocar(j1);
        tablero.colocar(j2);

        j2.disparar();
        tablero.actualizar(reloj);
        tablero.actualizar(reloj);

        Coordenada pos0 = new Coordenada(j1.getCoordenada().getX(), j1.getCoordenada().getY());
        j1.cambiarDireccion(Direccion.DERECHA);
        j1.mover();
        assertEquals(pos0.getX(), j1.getCoordenada().getX());

        reloj.avanzarMs(1600);
        tablero.actualizar(reloj);

        Coordenada antes = new Coordenada(j1.getCoordenada().getX(), j1.getCoordenada().getY());
        j1.cambiarDireccion(Direccion.DERECHA);
        j1.mover();
        assertNotEquals(antes.getX(), j1.getCoordenada().getX());
    }

    @Test
    @DisplayName("Bala enemiga hiere al jugador y a la tercera lo mata")
    void testBalaEnemigaHiereYALaTerceraMata() {

        tablero.colocar(j1);
        assertTrue(j1.estaActivo());

        for (int i = 0; i < 3; i++) {
            Bala bala = crearBala();
            tablero.colocar(bala);
            tablero.actualizar(reloj);
        }

        assertFalse(j1.estaActivo());
    }
}