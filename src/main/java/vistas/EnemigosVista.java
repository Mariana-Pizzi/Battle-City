package vistas;

import javafx.scene.canvas.GraphicsContext;
import java.util.List;

import modelo.entidades.Tamano;
import modelo.entidades.TanqueBridge;
import vistas.sprites.*;

public class EnemigosVista extends Vista {
    private final List<TanqueBridge> tanques;
    private final AtlasDeSprites atlas;
    private final boolean parpadeo;

    public EnemigosVista(List<TanqueBridge> tanques) {
        this.tanques = tanques;
        this.atlas = new AtlasDeSprites();
        this.parpadeo = false;
    }

    public void renderizar(GraphicsContext gc) {
        for (TanqueBridge tanque : tanques) {
            if(!tanque.estaActivo()) {
                super.dibujarImagen(gc, tanque, IdSprite.TANK_DESTROYED);
            } else {
                SpriteSet sprites = tanque.getAspecto().sprites();
                TanqueSprite tanqueSprite = new TanqueSprite(sprites, atlas);
                double x = tanque.getCoordenada().getX();
                double y = tanque.getCoordenada().getY();
                Tamano tam = tanque.getTamano();
                double angulo = tanque.getDireccion().anguloGrados();
                tanqueSprite.dibujar(gc, x, y, tam.getAncho(), tam.getLargo(), angulo, parpadeo);
            }
        }
    }
}
