package vistas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import modelo.entidades.Base;
import vistas.sprites.IdSprite;

public class BaseVista extends Vista {
    private final Base base;
    private final SpriteRepositorio repositorio;

    public BaseVista(Base base, SpriteRepositorio repositorio) {
        this.base = base;
        this.repositorio = repositorio;
    }

    public void renderizar(GraphicsContext gc) {
        double x = base.getCoordenada().getX();
        double y = base.getCoordenada().getY();
        Image image = repositorio.obtener(IdSprite.BASE);
        gc.drawImage(image, x, y);
    }
}
