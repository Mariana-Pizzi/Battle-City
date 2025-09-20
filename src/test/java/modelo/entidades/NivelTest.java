package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NivelTest {
    private Coordenada cBaseSpawn;
    private Base base;
    private Spawn spawn;

    private List<BloqueAgua> aguas;
    private List<BloqueAcero> aceros;
    private List<BloqueBosque> bosques;
    private List<BloqueLadrillo> ladrillos;

    private List<TanqueBasico> basicos;
    private List<TanqueRapido> rapidos;
    private List<TanqueBlindado> blindados;
    private List<TanquePotente> potentes;

    private TanqueBasico basico;

    private List<Jugador> jugadores;
    private List<TanqueJugador> tanquesJugadores;

    @BeforeEach
    void setUp() {
        cBaseSpawn = new Coordenada(390, 590);
        base  = new Base(cBaseSpawn);
        spawn = new Spawn(new Coordenada(390, 30));

        aguas = new ArrayList<>();
        aceros = new ArrayList<>();
        bosques = new ArrayList<>();
        ladrillos = new ArrayList<>();

        basicos = new ArrayList<>();
        basico = new TanqueBasico(new Coordenada(100, 100));
        rapidos = new ArrayList<>();
        blindados = new ArrayList<>();
        potentes = new ArrayList<>();

        tanquesJugadores = new ArrayList<>();
        TanqueJugador tj1 = new TanqueJugador(new Coordenada(290, 590));
        tanquesJugadores.add(tj1);
        TanqueJugador tj2 = new TanqueJugador(new Coordenada(510, 590));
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

        Nivel nivel = new Nivel(
                tanquesJugadores, base, spawn,
                aguas, aceros, bosques, ladrillos,
                rapidos, basicos, blindados, potentes
        );

        assertEquals(Estado.VICTORIA, nivel.verificarEstadoNivel());
        assertTrue(nivel.nivelSuperado());
    }

    @Test
    @DisplayName("Con al menos un enemigo vivo y base intacta → estado CORRIENDO")
    void conEnemigoVivoBaseIntactaCorriendo() {

        basicos.add(basico);

        Nivel nivel = new Nivel(
                tanquesJugadores, base, spawn,
                aguas, aceros, bosques, ladrillos,
                rapidos, basicos, blindados, potentes
        );

        assertEquals(Estado.CORRIENDO, nivel.verificarEstadoNivel());
        assertTrue(nivel.verificarEnemigosVivos());
        assertFalse(nivel.nivelSuperado());
    }

    @Test
    @DisplayName("Base destruida (aunque haya enemigos) → estado DERROTA")
    void baseDestruidaDevuelveDerrota() {
        basicos.add(basico);

        Nivel nivel = new Nivel(
                tanquesJugadores, base, spawn,
                aguas, aceros, bosques, ladrillos,
                rapidos, basicos, blindados, potentes
        );

        base.recibirDano(1);
        assertEquals(Estado.DERROTA, nivel.verificarEstadoNivel());
    }

}