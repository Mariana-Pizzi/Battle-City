package vistas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import modelo.entidades.Tamano;
import modelo.interfaces.Posicionable;
import vistas.sprites.AtlasDeSprites;
import vistas.sprites.IdSprite;

public abstract class Vista {
    private final AtlasDeSprites atlas;

    public Vista() {
        this.atlas = new AtlasDeSprites();
    }

    abstract void renderizar(GraphicsContext gc);

    protected void dibujarImagen(GraphicsContext gc, Posicionable p, IdSprite sprite) {
        Image img = atlas.get(sprite);
        if (img == null) return;
        double x = p.getCoordenada().getX();
        double y = p.getCoordenada().getY();
        Tamano t = p.getTamano();
        gc.drawImage(img, x, y, t.getAncho(), t.getLargo());
    }
}
