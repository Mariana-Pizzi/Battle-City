package vistas.sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class TanqueSprite {
    private final SpriteSet sprites;
    private final AtlasDeSprites atlas;

    public TanqueSprite(SpriteSet sprites, AtlasDeSprites atlas) {
        this.sprites = sprites;
        this.atlas = atlas;
    }

    public void dibujar(GraphicsContext gc, double x, double y, int ancho, int alto, double angulo, boolean alternarCuadro) {
        IdSprite sprite = sprites.seleccionar(alternarCuadro);
        Image img = atlas.get(sprite);
        if (img == null) {
            return;
        }

        gc.save();
        double cx = x + ancho / 2.0;
        double cy = y + alto  / 2.0;
        gc.translate(cx, cy);
        gc.rotate(angulo);
        gc.drawImage(img, -ancho / 2.0, -alto / 2.0, ancho, alto);
        gc.restore();
    }
}
