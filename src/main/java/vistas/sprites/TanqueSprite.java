package vistas.sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class TanqueSprite {
    private final Tipo tipo;
    private final AtlasDeSprites atlas;

    public TanqueSprite(Tipo tipo, AtlasDeSprites atlas) {
        this.tipo = tipo;
        this.atlas = atlas;
    }

    public void dibujar(GraphicsContext gc, double x, double y, int ancho, int alto, double angulo, boolean alternarCuadro) {
        String ruta = switch (tipo) {
            case JUGADOR1 -> alternarCuadro
                    ? "/imagenes/jugadores/Player1Tank0_20x20.png"
                    : "/imagenes/jugadores/Player1Tank1_20x20.png";
            case JUGADOR2 -> alternarCuadro
                    ? "/imagenes/jugadores/Player2Tank0_20x20.png"
                    : "/imagenes/jugadores/Player2Tank1_20x20.png";
            case ENEMIGO_BASICO -> alternarCuadro
                    ? "/imagenes/Enemigos/EnemyTankRegular1_20x20.png"
                    : "/imagenes/Enemigos/EnemyTankRegular0_20x20.png";
            case ENEMIGO_BLINDADO -> alternarCuadro
                    ? "/imagenes/Enemigos/EnemyTankHeavy0_20x20.png"
                    : "/imagenes/Enemigos/EnemyTankHeavy1_20x20.png";
            case ENEMIGO_POTENTE -> alternarCuadro
                    ? "/imagenes/Enemigos/EnemyTankPowerful0_20x20.png"
                    : "/imagenes/Enemigos/EnemyTankPowerful1_20x20.png";
            case ENEMIGO_RAPIDO -> alternarCuadro
                    ? "/imagenes/Enemigos/EnemyTankFast0_20x20.png"
                    : "/imagenes/Enemigos/EnemyTankFast1_20x20.png";
        };

        Image img = atlas.get(ruta);
        if (img == null) return;

        gc.save();
        double cx = x + ancho / 2.0;
        double cy = y + alto  / 2.0;
        gc.translate(cx, cy);
        gc.rotate(angulo);
        gc.drawImage(img, -ancho / 2.0, -alto / 2.0, ancho, alto);
        gc.restore();
    }
}
