package vistas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import modelo.entidades.Direccion;
import modelo.entidades.Tamano;
import modelo.entidades.TanqueBridge;
import vistas.sprites.AtlasDeSprites;
import vistas.sprites.TanqueSprite;
import vistas.sprites.Tipo;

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

    private double anguloPara(Direccion direccion) {
        return switch (direccion) {
            case ARRIBA -> 0.0;
            case DERECHA -> 90.0;
            case ABAJO -> 180.0;
            case IZQUIERDA -> 270.0;
        };
    }

    private void dibujarJugador(GraphicsContext gc, TanqueBridge t, int i) {
        if (!t.estaActivo()) {
            super.dibujarImagen(gc, t, "/imagenes/TankDestroyed_20x20.png");
        } else {
            double x = t.getCoordenada().getX();
            double y = t.getCoordenada().getY();
            Tamano tam = t.getTamano();
            double angulo = anguloPara(t.getDireccion());
            if (i == 1) {
                TanqueSprite spriteJ1 = new TanqueSprite(Tipo.JUGADOR1, atlas);
                spriteJ1.dibujar(gc, x, y, tam.getAncho(), tam.getLargo(), angulo, parpadeo);
            } else {
                TanqueSprite spriteJ2 = new TanqueSprite(Tipo.JUGADOR2, atlas);
                spriteJ2.dibujar(gc, x, y, tam.getAncho(), tam.getLargo(), angulo, parpadeo);
            }
        }
    }

    public void renderizar(GraphicsContext gc) {
        if (tanques.isEmpty()) {
            return;
        }
        dibujarJugador(gc, tanques.get(0), 1);
        if (tanques.size() > 1) dibujarJugador(gc, tanques.get(1), 2);
    }
}
