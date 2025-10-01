package vistas;

import controladores.ControladorJuego;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import vistas.interfaces.ManejadorDisparo;
import vistas.interfaces.ManejadorSalida;

import java.util.HashSet;
import java.util.Set;

public class EntradaTeclado {
    private final Set<KeyCode> teclasPresionadas;

    public EntradaTeclado(Scene escena, ManejadorDisparo disparoJ1, ManejadorDisparo disparoJ2, ManejadorSalida alSalir) {
        this.teclasPresionadas = new HashSet<>();
        escena.setOnKeyPressed(e -> {
            teclasPresionadas.add(e.getCode());
            if (e.getCode() == KeyCode.SPACE && disparoJ1 != null) disparoJ1.alDisparar();
            if (e.getCode() == KeyCode.ENTER && disparoJ2 != null) disparoJ2.alDisparar();
            if (e.getCode() == KeyCode.ESCAPE && alSalir != null) alSalir.alSalir();
        });
        escena.setOnKeyReleased(e -> teclasPresionadas.remove(e.getCode()));
    }

    void actualizarMovimiento(ControladorJuego controlador) {
        boolean arriba1 = teclasPresionadas.contains(KeyCode.W);
        boolean abajo1 = teclasPresionadas.contains(KeyCode.S);
        boolean izquierda1 = teclasPresionadas.contains(KeyCode.A);
        boolean derecha1 = teclasPresionadas.contains(KeyCode.D);
        controlador.setMovimientoJugador(1, arriba1, abajo1, izquierda1, derecha1);

        if (controlador.getCantidadJugadores() >= 2) {
            boolean arriba2 = teclasPresionadas.contains(KeyCode.UP);
            boolean abajo2 = teclasPresionadas.contains(KeyCode.DOWN);
            boolean izquierda2 = teclasPresionadas.contains(KeyCode.LEFT);
            boolean derecha2 = teclasPresionadas.contains(KeyCode.RIGHT);
            controlador.setMovimientoJugador(2, arriba2, abajo2, izquierda2, derecha2);
        }
    }
}
