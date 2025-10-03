package vistas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import modelo.entidades.Direccion;
import modelo.entidades.Tamano;
import modelo.entidades.TanqueBridge;
import vistas.sprites.*;

import java.util.List;

public class JugadoresVista extends Vista {
    private List<TanqueBridge> tanques;
    private AtlasDeSprites atlas;
    private boolean parpadeo;

    public JugadoresVista(List<TanqueBridge> tanques, SpriteRepositorio repositorio, long ticks) {
        this.tanques = tanques;
        this.atlas = new AtlasDeSprites();
        this.parpadeo = false;
    }
    /*
    private double anguloPara(Direccion direccion) {
        return switch (direccion) {
            case ARRIBA -> 0.0;
            case DERECHA -> 90.0;
            case ABAJO -> 180.0;
            case IZQUIERDA -> 270.0;
        };
    }

     */

    private void dibujarJugador(GraphicsContext gc, TanqueBridge t) {
        if (!t.estaActivo()) {
            super.dibujarImagen(gc, t, IdSprite.TANK_DESTROYED);
        } else {
            double x = t.getCoordenada().getX();
            double y = t.getCoordenada().getY();
            Tamano tam = t.getTamano();
            double angulo = t.getDireccion().anguloGrados();
            SpriteSet sprites = t.getAspecto().sprites();
            TanqueSprite sprite = new TanqueSprite(sprites, atlas);
            sprite.dibujar(gc, x, y, tam.getAncho(), tam.getLargo(), angulo, parpadeo);
        }
    }

    public void renderizar(GraphicsContext gc) {
        for (TanqueBridge tanque : tanques) {
            dibujarJugador(gc, tanque);
        }
    }
}
