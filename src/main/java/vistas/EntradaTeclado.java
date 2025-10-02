package vistas;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;

import java.util.HashSet;
import java.util.Set;

public class EntradaTeclado {
    private final Set<KeyCode> teclasPresionadas;
    private final Set<KeyCode> teclasRecienPresionadas;

    public EntradaTeclado(Scene escena) {
        this.teclasPresionadas = new HashSet<>();
        this.teclasRecienPresionadas = new HashSet<>();
        escena.setOnKeyPressed(e -> {
            if (teclasPresionadas.add(e.getCode())) {
                teclasRecienPresionadas.add(e.getCode());
            }
        });
        escena.setOnKeyReleased(e -> {
            teclasPresionadas.remove(e.getCode());
            teclasRecienPresionadas.remove(e.getCode());
        });
    }

    public Set<KeyCode> getTeclasPresionadas() {
        return teclasPresionadas;
    }

    public Set<KeyCode> consumirTeclasRecienPresionadas() {
        var recientes = Set.copyOf(teclasRecienPresionadas);
        teclasRecienPresionadas.clear();
        return recientes;
    }
}
