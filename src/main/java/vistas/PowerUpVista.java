package vistas;

import javafx.scene.canvas.GraphicsContext;
import modelo.entidades.PowerUps.PowerUp;
import modelo.entidades.Tablero;

public class PowerUpVista extends Vista {
    private Tablero tablero;
    private SpriteRepositorio repositorio;

    public PowerUpVista(Tablero tablero, SpriteRepositorio repositorio) {
        this.tablero = tablero;
        this.repositorio = repositorio;
    }

    public void renderizar(GraphicsContext gc) {
        PowerUp powerUp = (tablero != null) ? tablero.getPowerUp() : null;
        if (powerUp != null && powerUp.estaActivo()) {
            String ruta = switch (powerUp.getSpriteKey()) {
                case "Grenade" -> "/imagenes/PowerUps/PowerUp-Grenade20x20.png";
                case "Star" -> "/imagenes/PowerUps/PowerUp-Star20x20.png";
                case "Helmet" -> "/imagenes/PowerUps/PowerUp-Helmet20x20.png";
                default -> null;
            };
            if (ruta != null) dibujarImagen(gc, powerUp, ruta);
        }
    }
}
