package vistas;

import javafx.scene.canvas.GraphicsContext;
import modelo.entidades.Bloques.Bloque;

import java.util.List;

public class BloquesVista extends Vista {
    private final List<Bloque> bloques;

    public BloquesVista(List<Bloque> bloques) {
        this.bloques = bloques;
    }

    public void renderizar(GraphicsContext gc) {
        for (Bloque b : bloques) {
            if (b.estaDestruido()) {
                continue;
            }
            super.dibujarImagen(gc, b, b.getSpriteId());
        }
    }
}
