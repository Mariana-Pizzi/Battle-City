package vistas;

import javafx.scene.canvas.GraphicsContext;
import modelo.entidades.Bloques.Bloque;

import java.util.List;

public class BloquesVista extends Vista {
    private List<Bloque> bloques;

    public BloquesVista(List<Bloque> bloques) {
        this.bloques = bloques;
    }

    public void renderizar(GraphicsContext gc) {
        for (Bloque b : bloques) {
            if (b.estaDestruido()) continue;
            String k = b.getSpriteKey();
            String ruta = switch (k) {
                case "brickBlock" -> "/imagenes/Bloques/BrickBlock20x20.png";
                case "steelBlock" -> "/imagenes/Bloques/SteelBlock20x20.png";
                case "waterBlock" -> "/imagenes/Bloques/Water20x20.png";
                case "forestBlock" -> "/imagenes/Bloques/Forest20x20.png";
                default -> null;
            };
            if (ruta != null) super.dibujarImagen(gc, b, ruta);
        }
    }
}
