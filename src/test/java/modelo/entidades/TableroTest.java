package modelo.entidades;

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

    static class RelojFijo extends Reloj {
        private final long now;
        RelojFijo(long now) { this.now = now; }
        @Override public double milisDesdeUltimoAvance() { return 0.0; }
        @Override public long tiempoActualNanos() { return now; }
    }

    static final class RelojDtCero2 extends Reloj {
        private final long fijo = System.nanoTime();
        @Override public double milisDesdeUltimoAvance() { return 0.0; }
        @Override public long tiempoActualNanos() { return fijo; }
    }

    @BeforeEach
    void setUp() {
        constructor = new ConstructorDeBloques();
        fabricaLadrillo = new BloqueLadrilloFactory();
        coordenada = new Coordenada(100, 100);
        ladrillo = constructor.crearBloque(coordenada, fabricaLadrillo);
    }

    @Test
    @DisplayName("Integración Tablero completo — bala vs tanque, bala vs bloque, bala vs base")
    void tableroColisionesIntegrado() {
        Tablero tablero = new Tablero();
        Reloj reloj   = new TableroTest.RelojFijo(System.nanoTime());

        TanqueEnemigo enemigo = new TanqueBasico(new Coordenada(300, 300));
        tablero.colocar(enemigo);

        Bloque ladrillo2 = constructor.crearBloque(new Coordenada(320, 300), fabricaLadrillo);
        tablero.colocar(ladrillo2);

        Base base = new Base(new Coordenada(340, 300));
        tablero.colocar(base);

        Bala b1 = new Bala(new Coordenada(300, 300), Direccion.DERECHA, 1, OrigenBala.ENEMIGO);
        tablero.colocar(b1);
        tablero.actualizar(reloj);
        assertFalse(b1.estaActivo());
        assertFalse(enemigo.estaActivo());

        for (int i = 0; i < 3; i++) {
            Bala b = new Bala(new Coordenada(320, 300), Direccion.DERECHA, 1, OrigenBala.ENEMIGO);
            tablero.colocar(b);
            tablero.actualizar(reloj);
        }
        assertTrue(ladrillo2.estaDestruido());

        Bala b2 = new Bala(new Coordenada(340, 300), Direccion.IZQUIERDA, 1, OrigenBala.ENEMIGO);
        tablero.colocar(b2);
        tablero.actualizar(reloj);
        assertTrue(base.estaDestruida());
    }

    @Test
    @DisplayName("Tanque crea bala, pero el registro lo hace Tablero en actualizar()")
    void disparoSeRegistraEnTableroEnActualizar() {
        Tablero tablero = new Tablero();
        Reloj reloj = new RelojFijo(System.nanoTime());

        TanqueJugador jugador = new TanqueJugador(new Coordenada(100, 100));
        tablero.colocar(jugador);

        tablero.colocar(ladrillo);

        Bala creada = jugador.disparar();
        assertFalse(ladrillo.estaDestruido());
        tablero.actualizar(reloj);
        Bala creada3 = jugador.disparar();
        assertFalse(ladrillo.estaDestruido());
        tablero.actualizar(reloj);
        Bala creada2 = jugador.disparar();
        assertFalse(ladrillo.estaDestruido());

        tablero.actualizar(reloj);
        assertTrue(ladrillo.estaDestruido());
    }

    @Test
    @DisplayName("Tanque crea bala, Tablero la registra en actualizar(), bala impacta ladrillo (1/3)")
    void disparoSeRegistraYColisionaConLadrillo() {
        Tablero tablero = new Tablero();
        Reloj reloj = new RelojFijo(System.nanoTime());

        TanqueJugador jugador = new TanqueJugador(new Coordenada(100, 100));
        tablero.colocar(jugador);

        tablero.colocar(ladrillo);

        Bala bala = jugador.disparar();
        assertNotNull(bala);
        assertTrue(bala.estaActivo());
        assertFalse(ladrillo.estaDestruido());

        tablero.actualizar(reloj);

        assertFalse(bala.estaActivo());
        assertFalse(ladrillo.estaDestruido());
        assertTrue(jugador.puedeDisparar());
    }

    @Test
    @DisplayName("Tablero registra balas y tras 3 impactos el ladrillo se destruye")
    void ladrilloSeRompeTrasTresImpactos() {
        Tablero tablero = new Tablero();
        Reloj reloj = new RelojDtCero2();

        TanqueJugador jugador = new TanqueJugador(new Coordenada(100, 100));
        tablero.colocar(jugador);

        tablero.colocar(ladrillo);
        for (int i = 1; i <= 3; i++) {
            Bala bala = jugador.disparar();
            assertNotNull(bala);
            tablero.actualizar(reloj);
            if (i < 3) {
                assertFalse(ladrillo.estaDestruido());
            }

        }
        assertTrue(ladrillo.estaDestruido());
    }
}