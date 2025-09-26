package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PowerUpTest {
    static class RelojControlable extends Reloj {
        private long now;
        RelojControlable(long startNanos) { this.now = startNanos; }
        public void avanzarMs(long ms) { this.now += ms * 1_000_000L; }
        @Override public long tiempoActualNanos() { return now; }
        @Override public double milisDesdeUltimoAvance() { return 0.0; }
    }

    private static void setPowerUp(Tablero tablero, PowerUp pu) {
        try {
            Field fCol = Tablero.class.getDeclaredField("sistemaColisiones");
            fCol.setAccessible(true);
            Object sistemaColisiones = fCol.get(tablero);

            Field fSys = sistemaColisiones.getClass().getDeclaredField("powerUps");
            fSys.setAccessible(true);
            Object sistemaPowerUps = fSys.get(sistemaColisiones);

            Field fList = sistemaPowerUps.getClass().getDeclaredField("powerUpActual");
            fList.setAccessible(true);
            fList.set(sistemaPowerUps, pu);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo setear powerUpActual", e);
        }
    }

    private Tablero tablero;
    private RelojControlable reloj;
    private TanqueEnemigo e1;
    private TanqueEnemigo e2;
    private TanqueJugador j;
    private Coordenada c;
    private Coordenada c2;
    private TanqueBlindado blindado;

    @BeforeEach
    void setUp() {
        tablero = new Tablero();
        reloj = new RelojControlable(System.nanoTime());
        e1 = new TanqueBasico(new Coordenada(200, 200));
        e2 = new TanqueBlindado(new Coordenada(220, 200));
        c = new Coordenada(100, 100);
        j = new TanqueJugador(c);
        c2 = new Coordenada(120, 100);
        blindado = new TanqueBlindado(c2);
    }

    private Bala crearBala() {
        return new Bala(c, Direccion.ARRIBA, 1, OrigenBala.ENEMIGO);
    }

    @Test
    @DisplayName("Granada al pisarla, destruye todos los enemigos en tablero")
    void testGranadaDestruyeTodosLosEnemigos() {
        tablero.colocar(e1);
        tablero.colocar(e2);
        tablero.colocar(j);

        assertTrue(e1.estaActivo());
        assertTrue(e2.estaActivo());

        setPowerUp(tablero, new PowerUp(c, new EfectoGranada()));

        j.prepararTick(reloj);
        tablero.actualizar(reloj);
        assertFalse(e1.estaActivo());
        assertFalse(e2.estaActivo());
    }

    @Test
    @DisplayName("Casco: 3 disparos durante 10s no hieren; tras 11s, 3 disparos sí matan")
    void tesCascoInvulnerabilidadTemporalNoHieren() {
        tablero.colocar(j);
        setPowerUp(tablero, new PowerUp(c, new EfectoCasco()));
        j.prepararTick(reloj);
        tablero.actualizar(reloj);

        for (int i = 0; i < 3; i++) {
            Bala bala = crearBala();
            tablero.colocar(bala);
            j.prepararTick(reloj);
            tablero.actualizar(reloj);
        }
        assertTrue(j.estaActivo());
    }

    @Test
    @DisplayName("Casco: 3 disparos durante 10s no hieren; tras 11s, 3 disparos sí matan")
    void tesCascoInvulnerabilidadTemporalHierenLuegoDePasar10s() {
        tablero.colocar(j);
        setPowerUp(tablero, new PowerUp(c, new EfectoCasco()));
        j.prepararTick(reloj);
        tablero.actualizar(reloj);

        for (int i = 0; i < 3; i++) {
            Bala bala = crearBala();
            tablero.colocar(bala);
            j.prepararTick(reloj);
            tablero.actualizar(reloj);
        }

        reloj.avanzarMs(11_000);

        for (int i = 0; i < 3; i++) {
            Bala bala = crearBala();
            tablero.colocar(bala);
            j.prepararTick(reloj);
            tablero.actualizar(reloj);
        }
        assertFalse(j.estaActivo());
    }

    @Test
    @DisplayName("Estrella: el disparo del jugador mata de un tiro a un blindado")
    void testEstrellaMejoraDisparoMataBlindadoDe1Disparo() {
        tablero.colocar(j);
        setPowerUp(tablero, new PowerUp(c, new EfectoEstrella()));
        j.prepararTick(reloj);

        tablero.actualizar(reloj);
        tablero.colocar(blindado);
        assertTrue(blindado.estaActivo());

        Bala balaJ = new Bala(c2, Direccion.ARRIBA, j.fuerzaDisparo, OrigenBala.JUGADOR);
        tablero.colocar(balaJ);
        j.prepararTick(reloj);
        tablero.actualizar(reloj);
        assertFalse(blindado.estaActivo());
    }
}