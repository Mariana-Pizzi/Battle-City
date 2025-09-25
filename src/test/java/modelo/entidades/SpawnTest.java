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

    static class TableroTest extends Tablero {
        final List<TanqueEnemigo> enemigosColocados = new ArrayList<>();

        @Override public void visitarTanqueEnemigo(TanqueEnemigo te) {
            super.visitarTanqueEnemigo(te);
            enemigosColocados.add(te);
        }
    }

    private RelojControlable reloj;
    private TableroTest tablero;

    @BeforeEach
    void setUp() {
        reloj = new RelojControlable(1_000_000_000L); // t=1s
        tablero = new TableroTest();
    }

    @Test
    @DisplayName("Spawnea en el borde superior 5 enemigos")
    void testSpawneaEnBordeSuperior() {
        Spawn spawn = new Spawn(5);

        for (int i = 0; i < 5; i++) {
            spawn.tick(reloj, tablero);
        }

        assertEquals(5, tablero.enemigosColocados.size());

        int xMax = 800 - Tanque.TAMANO.getAncho(); // 780

        for (TanqueEnemigo e : tablero.enemigosColocados) {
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

        assertEquals(10, tablero.enemigosColocados.size());
        assertFalse(spawn.tienePendientes());
    }

    @Test
    @DisplayName("Si se piden menos de 10, spawnea los pedidos siempre dentro del minuto")
    void spawneaMinimoDePendientes() {
        Spawn spawn = new Spawn(4);

        for (int i = 0; i < 10; i++) spawn.tick(reloj, tablero);
        assertEquals(4, tablero.enemigosColocados.size());
        assertFalse(spawn.tienePendientes());
    }
}
