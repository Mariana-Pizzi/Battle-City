package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SpawnTest {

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

    private RelojControlable reloj;
    private Tablero tablero;

    @BeforeEach
    void setUp() {
        reloj = new RelojControlable(1_000_000_000L); // t=1s
        tablero = new Tablero();
    }

    @Test
    @DisplayName("Spawnea en el borde superior 5 enemigos")
    void testSpawneaEnBordeSuperior() {
        Spawn spawn = new Spawn(5);

        for (int i = 0; i < 5; i++) {
            reloj.avanzarMs(100);
            spawn.tick(reloj, tablero);
        }

        assertEquals(5, tablero.getEnemigos().size());

        int xMax = 800 - TanqueBridge.TAMANO.getAncho(); // 780

        for (TanqueBridge e : tablero.getEnemigos()) {
            double x = e.getCoordenada().getX();
            double y = e.getCoordenada().getY();
            assertEquals(0.0, y, "Todo enemigo spawneado debe spwanear en borde superior");
            assertTrue(x >= 0.0 && x <= xMax);
        }
    }

    @Test
    @DisplayName("En 60s solo deben spawnearse 10 aunque sean más")
    void tesRespetaLimiteDiezPorMinuto() {
        Spawn spawn = new Spawn(30);

        for (int i = 0; i < 50; i++) {
            spawn.tick(reloj, tablero);
            reloj.avanzarMs(100);
        }

        assertEquals(10, tablero.getEnemigos().size());
        assertFalse(spawn.tienePendientes());
    }

    @Test
    @DisplayName("Si se piden menos de 10, spawnea los pedidos siempre dentro del minuto")
    void spawneaMinimoDePendientes() {
        Spawn spawn = new Spawn(4);

        for (int i = 0; i < 10; i++) spawn.tick(reloj, tablero);
        assertEquals(4, tablero.getEnemigos().size());
        assertFalse(spawn.tienePendientes());
    }
}
