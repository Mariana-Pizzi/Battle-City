package vistas;

import javafx.scene.canvas.GraphicsContext;
import modelo.entidades.PowerUp;

public class PowerUpVista extends Vista {
    private PowerUp powerUp;
    private SpriteRepositorio repositorio;

    public PowerUpVista(PowerUp powerUp, SpriteRepositorio repositorio) {
        this.powerUp = powerUp;
        this.repositorio = repositorio;
    }

    public void renderizar(GraphicsContext gc) {
        if (powerUp != null && powerUp.estaActivo()) {
            String ruta = switch (powerUp.getSpriteKey()) {
                case "Grenade" -> "/imagenes/PowerUp-Grenade20x20.png";
                case "Star" -> "/imagenes/PowerUp-Star20x20.png";
                case "Helmet" -> "/imagenes/PowerUp-Helmet20x20.png";
                default -> null;
            };
            if (ruta != null) dibujarImagen(gc, powerUp, ruta);
        }
    }
}
