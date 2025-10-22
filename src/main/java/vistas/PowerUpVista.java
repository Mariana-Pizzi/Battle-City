package vistas;

import javafx.scene.canvas.GraphicsContext;
import modelo.entidades.PowerUps.PowerUp;
import modelo.entidades.Tablero;

public class PowerUpVista extends Vista {
    private final Tablero tablero;

    public PowerUpVista(Tablero tablero) {
        this.tablero = tablero;
    }

    public void renderizar(GraphicsContext gc) {
        PowerUp powerUp = (tablero != null) ? tablero.getPowerUp() : null;
        if (powerUp != null && powerUp.estaActivo()) {
            dibujarImagen(gc, powerUp, powerUp.getSpriteId());
        }
    }
}
