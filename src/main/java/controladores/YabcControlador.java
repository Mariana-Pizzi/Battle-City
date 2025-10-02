package controladores;

import javafx.animation.AnimationTimer;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import modelo.entidades.*;
import vistas.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class YabcControlador {
    private static final long NS_POR_FRAME = 16_000_000L;

    private static final Map<KeyCode, Accion> HOLD_ACTIONS = Map.ofEntries(
            Map.entry(KeyCode.W, new AccionMover(0, Direccion.ARRIBA)),
            Map.entry(KeyCode.S, new AccionMover(0, Direccion.ABAJO)),
            Map.entry(KeyCode.A, new AccionMover(0, Direccion.IZQUIERDA)),
            Map.entry(KeyCode.D, new AccionMover(0, Direccion.DERECHA)),
            Map.entry(KeyCode.UP, new AccionMover(1, Direccion.ARRIBA)),
            Map.entry(KeyCode.DOWN, new AccionMover(1, Direccion.ABAJO)),
            Map.entry(KeyCode.LEFT, new AccionMover(1, Direccion.IZQUIERDA)),
            Map.entry(KeyCode.RIGHT, new AccionMover(1, Direccion.DERECHA))
    );

    private static final Map<KeyCode, Accion> PRESS_ACTIONS = Map.ofEntries(
            Map.entry(KeyCode.SPACE, new AccionDisparar(0)),
            Map.entry(KeyCode.ENTER, new AccionDisparar(1))
    );

    private YABC yabc;
    private YabcVista vista;
    private Reloj reloj;

    private AnimationTimer actualizarLoop;
    private AnimationTimer vistaRenderizarLoop;

    public YabcControlador(YABC yabc, YabcVista vista, Stage stage) {
        this.yabc = yabc;
        this.vista = vista;
        this.reloj = new Reloj();

        stage.setTitle("YABC - Yet Another Battle City");

        this.actualizarLoop = new AnimationTimer() {
            static final long NANOSECONDS_PER_FRAME = YABC.MS_PER_FRAME * 1_000_000;

            long nanosAcumulados = 0;
            long ultimo = 0;

            @Override
            public void handle(long ahora) {
                if (ultimo == 0) {
                    ultimo = ahora;
                }
                long dt = ahora - ultimo;
                ultimo = ahora;

                nanosAcumulados += dt;
                while (nanosAcumulados > NANOSECONDS_PER_FRAME) {
                    nanosAcumulados -= NANOSECONDS_PER_FRAME;
                    actualizarJuego();
                }
            }
        };

        this.vistaRenderizarLoop = new AnimationTimer() {
            @Override public void handle(long ahora) {
                vista.renderizar();
            }
        };
    }

    public void empezar() {
        actualizarLoop.start();
        vistaRenderizarLoop.start();
    }

    public void parar() {
        actualizarLoop.stop();
        vistaRenderizarLoop.stop();
    }

    private <T> ArrayList<Accion> mapeoDeAccion(Iterable<T> keys, Map<T, Accion> map) {
        var acciones = new ArrayList<Accion>();
        for (var key : keys) {
            var accion = map.get(key);
            if (accion != null) {
                acciones.add(accion);
            }
        }
        return acciones;
    }

    private void actualizarJuego() {
        var accionesMovimiento = mapeoDeAccion(vista.getTeclasPresionadas(), HOLD_ACTIONS);
        var accionesDisparo = mapeoDeAccion(vista.consumirTeclasRecienPresionadas(), PRESS_ACTIONS);

        if (!accionesMovimiento.isEmpty() || !accionesDisparo.isEmpty()) {
            var todasLasAcciones = new ArrayList<Accion>(accionesMovimiento.size() + accionesDisparo.size());
            todasLasAcciones.addAll(accionesMovimiento);
            todasLasAcciones.addAll(accionesDisparo);

            for (var accion : todasLasAcciones) {
                accion.aplicar(yabc);
            }
        }

        reloj.avanzar();
        yabc.actualizar(reloj);
        vista.actualizarEstado(yabc.getEstado());
    }



    /*
    private Reloj reloj;
    private Nivel nivel;
    private Tablero tablero;
    private List<Jugador> jugadores;
    private int cantJugadores;

    // flags de movimiento: [jugadorIndex 1..2][0:up,1:down,2:left,3:right]
    private final boolean[][] mov = new boolean[3][4];

    public void iniciar(int cantJugadores) {
        this.cantJugadores = Math.max(1, Math.min(2, cantJugadores));
        this.reloj = new Reloj();

        AppConfig app = new AppConfig(new BloquesModulo(), new PowerUpsModulo(), new NivelesConfig());
        CargadorNivelXML loader = app.crearCargadorNiveles();
        List<Nivel> niveles = loader.cargarNivelesDesdeXML();
        this.nivel = niveles.getFirst();

        this.jugadores = new ArrayList<>(this.cantJugadores);
        for (int i = 1; i <= this.cantJugadores; i++) this.jugadores.add(new Jugador(i));
        this.nivel.iniciar(this.jugadores);
        this.tablero = this.nivel.getTablero();
    }

    public void setMovimientoJugador(int indice, boolean up, boolean down, boolean left, boolean right) {
        if (indice < 1 || indice > 2) return;
        mov[indice][0] = up;
        mov[indice][1] = down;
        mov[indice][2] = left;
        mov[indice][3] = right;
    }

    public boolean dispararJugador(int indice) {
        if (tablero == null) return false;
        List<TanqueBridge> js = tablero.getTanquesJugadores();
        int idx = indice - 1;
        if (idx >= 0 && idx < js.size()) {
            return js.get(idx).disparar() != null;
        }
        return false;
    }

    private void moverJugadorSegunFlags(TanqueBridge t, int idx) {
        if (t == null) return;
        if (mov[idx][0]) { t.cambiarDireccion(Direccion.ARRIBA); t.mover(); }
        else if (mov[idx][1]) { t.cambiarDireccion(Direccion.ABAJO); t.mover(); }
        else if (mov[idx][2]) { t.cambiarDireccion(Direccion.IZQUIERDA); t.mover(); }
        else if (mov[idx][3]) { t.cambiarDireccion(Direccion.DERECHA); t.mover(); }
    }

    public void tick() {
        if (nivel == null || tablero == null) return;
        reloj.avanzar();

        List<TanqueBridge> js = tablero.getTanquesJugadores();
        if (!js.isEmpty()) moverJugadorSegunFlags(js.get(0), 1);
        if (js.size() > 1) moverJugadorSegunFlags(js.get(1), 2);

        // Actualiza spawn y tablero
        nivel.actualizar(reloj);
    }

    public Tablero getTablero() {
        return tablero;
    }

    public int getCantidadJugadores() {
        return cantJugadores;
    }

    public boolean hayDerrota() {
        return tablero != null && tablero.baseDestruida() && !tablero.hayJugadoresVivos();
    }

    public boolean hayVictoria() {
        return tablero != null && !tablero.hayEnemigosVivos() && !tablero.haySpawnsPendientes();
    }

     */

}
