package modelo.entidades;

import modelo.entidades.Tanques.TanqueBasicoFactory;
import modelo.entidades.Tanques.TanqueBlindadoFactory;
import modelo.entidades.Tanques.TanqueJugadorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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

    private Tablero tablero;
    private RelojControlable reloj;
    private TanqueBridge e1;
    private TanqueBridge e2;
    private TanqueBridge j;
    private Coordenada c;
    private Coordenada c2;
    private TanqueBridge blindado;

    @BeforeEach
    void setUp() {
        tablero = new Tablero();
        reloj = new RelojControlable(System.nanoTime());
        e1 = new TanqueBasicoFactory().crear(new Coordenada(200, 200));
        e2 = new TanqueBlindadoFactory().crear(new Coordenada(220, 200));
        c = new Coordenada(100, 100);
        j = new TanqueJugadorFactory().crear(c);
        c2 = new Coordenada(120, 100);
        blindado = new TanqueBlindadoFactory().crear(c2);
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

        EfectoGranada powerUp = new EfectoGranada();
        powerUp.aplicar(j, tablero, reloj);

        tablero.actualizar(reloj);
        assertFalse(e1.estaActivo());
        assertFalse(e2.estaActivo());
    }

    @Test
    @DisplayName("Casco: 3 disparos durante 10s no hieren; tras 11s, 3 disparos sí matan")
    void tesCascoInvulnerabilidadTemporalNoHieren() {
        tablero.colocar(j);

        EfectoCasco powerUp = new EfectoCasco();
        powerUp.aplicar(j, tablero, reloj);

        tablero.actualizar(reloj);

        for (int i = 0; i < 3; i++) {
            Bala bala = crearBala();
            tablero.colocar(bala);
            tablero.actualizar(reloj);
        }
        assertTrue(j.estaActivo());
    }

    @Test
    @DisplayName("Casco: 3 disparos durante 10s no hieren; tras 11s, 3 disparos sí matan")
    void tesCascoInvulnerabilidadTemporalHierenLuegoDePasar10s() {
        tablero.colocar(j);

        EfectoCasco powerUp = new EfectoCasco();
        powerUp.aplicar(j, tablero, reloj);

        tablero.actualizar(reloj);

        for (int i = 0; i < 3; i++) {
            Bala bala = crearBala();
            tablero.colocar(bala);
            tablero.actualizar(reloj);
        }

        reloj.avanzarMs(11_000);
        tablero.actualizar(reloj);

        for (int i = 0; i < 3; i++) {
            Bala bala = crearBala();
            tablero.colocar(bala);
            tablero.actualizar(reloj);
        }
        assertFalse(j.estaActivo());
    }

    @Test
    @DisplayName("Estrella: el disparo del jugador mata de un tiro a un blindado")
    void testEstrellaMejoraDisparoMataBlindadoDe1Disparo() {
        tablero.colocar(j);
        EfectoEstrella powerUp = new EfectoEstrella();
        powerUp.aplicar(j, tablero, reloj);

        tablero.actualizar(reloj);
        tablero.colocar(blindado);
        assertTrue(blindado.estaActivo());

        Bala balaJ = new Bala(c2, Direccion.ARRIBA, j.getFuerzaDisparo(), OrigenBala.JUGADOR);
        tablero.colocar(balaJ);
        tablero.actualizar(reloj);
        assertFalse(blindado.estaActivo());
    }
}