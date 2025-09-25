package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TanqueJugadorTest {
    private TanqueJugador tanque;
    private Coordenada coord;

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

    @Test
    @DisplayName("Bala de jugador congela a otro jugador (no puede moverse, pero sí disparar)")
    void testJugadorQuedaCongeladoAlRecibirDisparoDeOtroJugador() {
        Tablero tablero = new Tablero();
        RelojControlable reloj = new RelojControlable(1_000_000_000L);

        TanqueJugador p1 = new TanqueJugador(new Coordenada(100, 100));
        TanqueJugador p2 = new TanqueJugador(new Coordenada(100, 100));

        tablero.colocar(p1);
        tablero.colocar(p2);

        p1.disparar();

        tablero.actualizar(reloj);

        Coordenada antes = new Coordenada(p2.getCoordenada().getX(), p2.getCoordenada().getY());
        p2.cambiarDireccion(Direccion.DERECHA);
        p2.mover();
        assertEquals(antes.getX(), p2.getCoordenada().getX());
        assertEquals(antes.getY(), p2.getCoordenada().getY());

        assertNotNull(p2.disparar());
    }

    @Test
    @DisplayName("Jugador se descongela automáticamente al pasar el tiempo de congelación")
    void testJugadorSeDescongelaTrasPasarElTiempo() {
        Tablero tablero = new Tablero();
        RelojControlable reloj = new RelojControlable(1_000_000_000L);

        TanqueJugador p1 = new TanqueJugador(new Coordenada(100, 100));
        TanqueJugador p2 = new TanqueJugador(new Coordenada(100, 100));
        tablero.colocar(p1);
        tablero.colocar(p2);

        p1.disparar();
        tablero.actualizar(reloj);

        Coordenada pos0 = new Coordenada(p2.getCoordenada().getX(), p2.getCoordenada().getY());
        p2.cambiarDireccion(Direccion.DERECHA);
        p2.mover();
        assertEquals(pos0.getX(), p2.getCoordenada().getX());

        reloj.avanzarMs(1600);
        tablero.actualizar(reloj);

        Coordenada antes = new Coordenada(p2.getCoordenada().getX(), p2.getCoordenada().getY());
        p2.cambiarDireccion(Direccion.DERECHA);
        p2.mover();
        assertNotEquals(antes.getX(), p2.getCoordenada().getX());
    }

    @Test
    @DisplayName("Bala enemiga hiere al jugador y a la tercera lo mata")
    void testBalaEnemigaHiereYALaTerceraMata() {
        Tablero tablero = new Tablero();
        RelojControlable reloj = new RelojControlable(2_000_000_000L);

        TanqueJugador jugador = new TanqueJugador(new Coordenada(200, 200));
        TanqueEnemigo enemigo = new TanqueBasico(new Coordenada(200, 200));

        tablero.colocar(jugador);
        tablero.colocar(enemigo);

        assertTrue(jugador.estaActivo());

        enemigo.disparar();
        tablero.actualizar(reloj);
        assertTrue(jugador.estaActivo());

        enemigo.disparar();
        tablero.actualizar(reloj);
        assertTrue(jugador.estaActivo());

        enemigo.disparar();
        tablero.actualizar(reloj);
        assertFalse(jugador.estaActivo());
    }

    //falta power ups (uno es que no recibe daño)
}