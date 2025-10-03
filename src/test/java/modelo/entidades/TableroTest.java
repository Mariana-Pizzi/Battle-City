package modelo.entidades;

import modelo.entidades.Bloques.Bloque;
import modelo.entidades.Bloques.BloqueLadrilloFactory;
import modelo.entidades.Bloques.ConstructorDeBloques;
import modelo.entidades.Tanques.TanqueBasicoFactory;
import modelo.entidades.Tanques.TanqueJugadorFactory;
import modelo.interfaces.BloqueFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TableroTest {
    private ConstructorDeBloques constructor;
    private BloqueFactory fabricaLadrillo;
    private Bloque ladrillo;
    private Coordenada coordenada;
    private TanqueBridge jugador;

    static class RelojPaso extends Reloj {
        private long nowNanos;
        private final long pasoMillis;

        RelojPaso(long startNanos, long pasoMillis) {
            this.nowNanos = startNanos;
            this.pasoMillis = pasoMillis;
        }

        @Override public double milisDesdeUltimoAvance() { return pasoMillis; }
        @Override public long tiempoActualNanos() { return nowNanos; }

        public void avanzar() { nowNanos += pasoMillis * 1_000_000L; }
    }

    private void runTicks(Tablero tablero, RelojPaso reloj, int n) {
        for (int i = 0; i < n; i++) {
            tablero.actualizar(reloj);
            reloj.avanzar();
        }
    }

    @BeforeEach
    void setUp() {
        constructor = new ConstructorDeBloques();
        fabricaLadrillo = new BloqueLadrilloFactory();
        coordenada = new Coordenada(100, 100);
        ladrillo = constructor.crearBloque(coordenada, fabricaLadrillo);
        jugador = new TanqueJugadorFactory().crear(new Coordenada(100, 100));
    }

    @Test
    @DisplayName("Integración Tablero completo — bala vs tanque, bala vs bloque, bala vs base")
    void tableroColisionesIntegrado() {
        Tablero tablero = new Tablero();
        RelojPaso reloj = new RelojPaso(System.nanoTime(), 16);

        TanqueBridge enemigo = new TanqueBasicoFactory().crear(new Coordenada(300, 300));
        tablero.colocar(enemigo);

        Bloque ladrillo2 = constructor.crearBloque(new Coordenada(320, 300), fabricaLadrillo);
        tablero.colocar(ladrillo2);

        Base base = new Base(new Coordenada(340, 300));
        tablero.colocar(base);

        TanqueBridge jugador = new TanqueJugadorFactory().crear(new Coordenada(320, 300));
        jugador.cambiarDireccion(Direccion.ARRIBA);
        Bala b1 = jugador.disparar();
        tablero.colocar(b1);

        runTicks(tablero, reloj, 1);
        assertFalse(enemigo.estaActivo());

        for (int i = 0; i < 3; i++) {
            Bala b = new Bala(new Coordenada(320, 300), Direccion.DERECHA, 1, OrigenBala.ENEMIGO);
            tablero.colocar(b);
            runTicks(tablero, reloj, 2);
        }
        assertTrue(ladrillo2.estaDestruido());

        Bala b2 = new Bala(new Coordenada(340, 300), Direccion.IZQUIERDA, 1, OrigenBala.ENEMIGO);
        tablero.colocar(b2);
        runTicks(tablero, reloj, 1);
        assertTrue(base.estaDestruida());
    }

    @Test
    @DisplayName("Tanque crea bala, Tablero la registra en actualizar(), bala impacta ladrillo (1/3)")
    void disparoSeRegistraYColisionaConLadrillo() {
        Tablero tablero = new Tablero();
        RelojPaso reloj = new RelojPaso(System.nanoTime(), 16);

        tablero.colocar(jugador);

        tablero.colocar(ladrillo);

        jugador.cambiarDireccion(Direccion.DERECHA);
        Bala bala = jugador.disparar();
        assertNotNull(bala);
        assertTrue(bala.estaActivo());
        assertFalse(ladrillo.estaDestruido());

        runTicks(tablero, reloj, 1);

        assertFalse(bala.estaActivo());
        assertFalse(ladrillo.estaDestruido());
        assertTrue(jugador.puedeDisparar());
    }

    @Test
    @DisplayName("Tablero registra balas y tras 3 impactos el ladrillo se destruye")
    void ladrilloSeRompeTrasTresImpactos() {
        Tablero tablero = new Tablero();
        RelojPaso reloj = new RelojPaso(System.nanoTime(), 16);

        tablero.colocar(jugador);

        tablero.colocar(ladrillo);
        jugador.cambiarDireccion(Direccion.DERECHA);

        for (int i = 1; i <= 3; i++) {
            Bala bala = jugador.disparar();
            assertNotNull(bala);
            runTicks(tablero, reloj, 2);
            if (i < 3) {
                assertFalse(ladrillo.estaDestruido());
            }

        }
        assertTrue(ladrillo.estaDestruido());
    }
}