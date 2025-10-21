package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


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
    private Spawn spawn;

    @BeforeEach
    void setUp() {
        reloj = new RelojControlable(1_000_000_000L); // t=1s
        tablero = new Tablero();
        spawn = new Spawn();
    }

    @Test
    @DisplayName("ventanaActiva: inicia activa y se vuelve inactiva tras 60s")
    void testVentanaActiva() {

        long t0 = 1_000L;
        assertTrue(spawn.ventanaActiva(t0), "La primera llamada debe inicializar e indicar activa");

        long dentro = t0 + 60_000_000_000L - 1; // 60s - 1ns
        assertTrue(spawn.ventanaActiva(dentro), "Antes de cumplir 60s debe seguir activa");

        long fuera = t0 + 60_000_000_000L + 1; // 60s + 1ns
        assertFalse(spawn.ventanaActiva(fuera), "Luego de 60s exactos debe estar inactiva");
    }

    @Test
    @DisplayName("No spawnea fuera de la ventana (luego de 60s)")
    void testNoSpawneaFueraDeVentana() {
        spawn.tick(reloj, tablero);

        reloj.avanzarMs(61 * 10_000);

        for (int i = 0; i < 10; i++) {
            spawn.tick(reloj, tablero);
            reloj.avanzarMs(5 * 10_000);
        }
        assertEquals(0, tablero.getEnemigos().size(), "No debe colocar enemigos fuera de la ventana");
    }

    @Test
    @DisplayName("Programa el primer spawn en el primer tick y spawnea cuando llega el tiempo")
    void testProgramaLuegoSpawnea() {
        RelojControlable reloj = new RelojControlable(0L);

        spawn.tick(reloj, tablero);
        assertEquals(0, tablero.getEnemigos().size(), "El primer tick sólo agenda el próximo spawn");

        reloj.avanzarMs(10_000);
        spawn.tick(reloj, tablero);

        assertEquals(1, tablero.getEnemigos().size(), "Debe haber colocado 1 enemigo");
    }

    @Test
    @DisplayName("Respeta el límite total por defecto (máximo 5 spawns en 60s)")
    void testRespetaLimitePorDefecto() {
        RelojControlable reloj = new RelojControlable(0L);
        spawn.tick(reloj, tablero);

        for (int i = 0; i < 10; i++) {
            reloj.avanzarMs(10_000);
            spawn.tick(reloj, tablero);
        }

        assertEquals(5, tablero.getEnemigos().size(), "El límite por defecto debe ser 5 spawns");
        assertFalse(spawn.tienePendientes(), "Al alcanzar el límite ya no debe haber pendientes");
    }

    @Test
    @DisplayName("Con cero pendientes no spawnea nunca")
    void testCeroPendientesNoSpawnea() {
        Spawn s = new Spawn(0);
        RelojControlable reloj = new RelojControlable(0L);

        s.tick(reloj, tablero);

        for (int i = 0; i < 10; i++) {
            reloj.avanzarMs(10_000);  // +10 s
            s.tick(reloj, tablero);
        }

        assertEquals(0, tablero.getEnemigos().size(), "No debe colocar enemigos si no hay pendientes");
        assertFalse(s.tienePendientes(), "No hay pendientes desde el inicio");
    }


    @Test
    @DisplayName("En 60s solo deben spawnearse 5 (limite por defecto) aunque sean más")
    void tesRespetaLimiteDiezPorMinuto() {
        Spawn spawn = new Spawn(30);

        spawn.tick(reloj, tablero);

        for (int i = 0; i < 50; i++) {
            spawn.tick(reloj, tablero);
            reloj.avanzarMs(10_000);
        }

        assertEquals(5, tablero.getEnemigos().size());
        assertFalse(spawn.tienePendientes());
    }

    @Test
    @DisplayName("Si se piden menos de 5, spawnea los pedidos siempre dentro del minuto")
    void spawneaMinimoDePendientes() {
        Spawn spawn = new Spawn(4);

        spawn.tick(reloj, tablero);

        for (int i = 0; i < 6; i++) {
            reloj.avanzarMs(10_000);
            spawn.tick(reloj, tablero);
        }
        assertEquals(4, tablero.getEnemigos().size());
        assertFalse(spawn.tienePendientes());
    }
}
