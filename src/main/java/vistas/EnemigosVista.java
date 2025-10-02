package vistas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.util.List;

import modelo.entidades.Direccion;
import modelo.entidades.Tamano;
import modelo.entidades.TanqueBridge;
import vistas.sprites.AtlasDeSprites;
import vistas.sprites.TanqueSprite;
import vistas.sprites.Tipo;

public class EnemigosVista extends Vista {
    private List<TanqueBridge> tanques;
    private AtlasDeSprites atlas;
    private boolean parpadeo;

    public EnemigosVista(List<TanqueBridge> tanques) {
        this.tanques = tanques;
        this.atlas = new AtlasDeSprites();
        this.parpadeo = false;
    }

    private TanqueSprite crearTanque(String k, AtlasDeSprites atlas) {
        return switch (k) {
            case "powerfulEnemy" -> new TanqueSprite(Tipo.ENEMIGO_POTENTE, atlas);
            case "heavyEnemy" -> new TanqueSprite(Tipo.ENEMIGO_BLINDADO, atlas);
            case "fastEnemy" -> new TanqueSprite(Tipo.ENEMIGO_RAPIDO, atlas);
            default -> new TanqueSprite(Tipo.ENEMIGO_BASICO, atlas);
        };
    }

    private double anguloPara(Direccion direccion) {
        return switch (direccion) {
            case ARRIBA -> 0.0;
            case DERECHA -> 90.0;
            case ABAJO -> 180.0;
            case IZQUIERDA -> 270.0;
        };
    }

    public void renderizar(GraphicsContext gc) {
        for (TanqueBridge tanque : tanques) {
            if(!tanque.estaActivo()) {
                super.dibujarImagen(gc, tanque, "/imagenes/TankDestroyed_20x20.png");
            } else {
                String k = tanque.getSpriteKey();
                TanqueSprite tanqueSprite = crearTanque(k, atlas);
                double x = tanque.getCoordenada().getX();
                double y = tanque.getCoordenada().getY();
                Tamano tam = tanque.getTamano();
                double angulo = anguloPara(tanque.getDireccion());
                tanqueSprite.dibujar(gc, x, y, tam.getAncho(), tam.getLargo(), angulo, parpadeo);
            }
        }
    }
}
