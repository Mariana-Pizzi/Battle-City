package modelo.entidades;

import modelo.entidades.Bloques.Bloque;
import modelo.entidades.Tanques.TanqueBasicoFactory;
import modelo.entidades.Tanques.TanqueJugadorFactory;
import modelo.excepciones.JugadoresNuloError;
import modelo.excepciones.RelojNuloError;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NivelTest {
    private Coordenada cBaseSpawn;
    private Base base;

    private List<Bloque> bloques;
    private List<TanqueBridge> enemigos;

    private TanqueBridge basico;

    private List<Jugador> jugadores;
    private List<TanqueBridge> tanquesJugadores;

    @BeforeEach
    void setUp() {
        cBaseSpawn = new Coordenada(390, 590);
        base  = new Base(cBaseSpawn);
        basico = new TanqueBasicoFactory().crear(new Coordenada(100, 100));
        bloques = new ArrayList<>();
        enemigos = new ArrayList<>();

        tanquesJugadores = new ArrayList<>();
        TanqueBridge tj1 = new TanqueJugadorFactory().crear(new Coordenada(290, 590));
        tanquesJugadores.add(tj1);
        TanqueBridge tj2 = new TanqueJugadorFactory().crear(new Coordenada(510, 590));
        tanquesJugadores.add(tj2);

        jugadores = new ArrayList<>();
        Jugador j1 = new Jugador(1);
        jugadores.add(j1);
        Jugador j2 = new Jugador(2);
        jugadores.add(j2);
    }

    @Test
    @DisplayName("Sin enemigos vivos → verificarEstadoNivel() devuelve VICTORIA")
    void sinEnemigosVivosDevuelveVictoria() {
        Nivel nivel = new Nivel(tanquesJugadores, base, bloques, enemigos);

        nivel.iniciar(jugadores);

        assertEquals(Estado.VICTORIA, nivel.verificarEstadoNivel());
    }

    @Test
    @DisplayName("Con al menos un enemigo vivo y base intacta → estado CORRIENDO")
    void conEnemigoVivoBaseIntactaCorriendo() {
        enemigos.add(basico);

        Nivel nivel = new Nivel(tanquesJugadores, base, bloques, enemigos);

        nivel.iniciar(jugadores);

        assertEquals(Estado.CORRIENDO, nivel.verificarEstadoNivel());
    }

    @Test
    @DisplayName("Base destruida (aunque haya enemigos) → estado DERROTA")
    void baseDestruidaDevuelveDerrota() {
        enemigos.add(basico);
        Nivel nivel = new Nivel(tanquesJugadores, base, bloques, enemigos);

        nivel.iniciar(jugadores);

        base.recibirDano(1);
        assertEquals(Estado.DERROTA, nivel.verificarEstadoNivel());
    }

    @Test
    @DisplayName("iniciar(null) lanza JugadoresNuloError")
    void iniciarConNullLanza() {
        Nivel nivel = new Nivel(tanquesJugadores, base, bloques, enemigos);
        assertThrows(JugadoresNuloError.class, () -> nivel.iniciar(null));
    }

    @Test
    @DisplayName("actualizar(null) lanza RelojNuloError")
    void actualizarConNullLanza() {
        Nivel nivel = new Nivel(tanquesJugadores, base, bloques, enemigos);
        assertThrows(RelojNuloError.class, () -> nivel.actualizar(null));
    }

    @Test
    @DisplayName("Con jugadores vivos y sin enemigos tras destruir el/los enemigos → VICTORIA")
    void victoriaCuandoNoQuedanEnemigos() {
        enemigos.add(basico);
        Nivel nivel = new Nivel(tanquesJugadores, base, bloques, enemigos);
        nivel.iniciar(jugadores);

        basico.recibirDano(1);

        assertEquals(Estado.VICTORIA, nivel.verificarEstadoNivel());
    }

}