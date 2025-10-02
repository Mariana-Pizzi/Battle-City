package vistas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import modelo.entidades.Bala;

import java.util.List;

public class BalasVista extends Vista {
    private List<Bala> balas;

    public BalasVista(List<Bala> balas) {
        this.balas = balas;
    }

    public void renderizar(GraphicsContext gc) {
        for (Bala b : balas) {
            if (b.estaActivo()) super.dibujarImagen(gc, b, "/imagenes/Shot.png");
        }
    }
}
