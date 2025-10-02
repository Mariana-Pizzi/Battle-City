package controladores;

import javafx.animation.AnimationTimer;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import modelo.entidades.*;
import vistas.*;

import java.util.ArrayList;
import java.util.Map;


public class YabcControlador {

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
        vista.iniciarAudio();
    }

    public void parar() {
        actualizarLoop.stop();
        vistaRenderizarLoop.stop();
        vista.detenerAudio();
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

        var eventosSonido = yabc.consumirEventosSonido();
        if (!eventosSonido.isEmpty()) {
            vista.reproducirSonidos(eventosSonido);
        }
    }
}
