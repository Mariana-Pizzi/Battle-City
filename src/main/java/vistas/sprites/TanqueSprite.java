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
                    ? "/imagenes/Player1Tank1_20x20.png"
                    : "/imagenes/Player1Tank0_20x20.png";
            case JUGADOR2 -> alternarCuadro
                    ? "/imagenes/Player2Tank1_20x20.png"
                    : "/imagenes/Player2Tank0_20x20.png";
            case ENEMIGO -> alternarCuadro
                    ? "/imagenes/EnemyTankRegular1_20x20.png"
                    : "/imagenes/EnemyTankRegular0_20x20.png";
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
