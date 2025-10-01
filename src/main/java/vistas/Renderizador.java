package vistas;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import modelo.entidades.*;
import modelo.interfaces.Posicionable;
import vistas.sprites.AtlasDeSprites;
import vistas.sprites.TanqueSprite;
import vistas.sprites.Tipo;


import java.util.HashMap;
import java.util.Map;


public class Renderizador {
    private final Canvas lienzo;
    private final GraphicsContext gc;
    private final Map<String, Image> cacheImagenes;
    private boolean parpadeo;
    private long ultimoParpadeo;
    private final AtlasDeSprites atlas;
    private final TanqueSprite spriteJ1;
    private final TanqueSprite spriteJ2;
    private final TanqueSprite spriteEnemigo;


    public Renderizador(Canvas lienzo) {
        this.lienzo = lienzo;
        this.gc = lienzo.getGraphicsContext2D();
        this.cacheImagenes = new HashMap<>();
        this.parpadeo = false;
        this.ultimoParpadeo = 0L;
        this.atlas = new AtlasDeSprites();
        this.spriteJ1 = new TanqueSprite(Tipo.JUGADOR1, atlas);
        this.spriteJ2 = new TanqueSprite(Tipo.JUGADOR2, atlas);
        this.spriteEnemigo = new TanqueSprite(Tipo.ENEMIGO, atlas);
    }

    public void avanzarAnimacion(long ahoraNanos) {
        if (ultimoParpadeo == 0L) ultimoParpadeo = ahoraNanos;
        if (ahoraNanos - ultimoParpadeo > 200_000_000L) {
            parpadeo = !parpadeo;
            ultimoParpadeo = ahoraNanos;
        }
    }

    public void limpiar() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, lienzo.getWidth(), lienzo.getHeight());
    }

    public void renderizar(Tablero tablero) {
        for (Bloque b : tablero.getBloques()) {
            if (b.estaDestruido()) continue;
            String k = b.getSpriteKey();
            if ("forestBlock".equals(k)) continue;
            String ruta = switch (k) {
                case "brickBlock" -> "/imagenes/BrickBlock20x20.png";
                case "steelBlock" -> "/imagenes/SteelBlock20x20.png";
                case "waterBlock" -> "/imagenes/Water20x20.png";
                default -> null;
            };
            if (ruta != null) dibujarEntidadImagen(b, ruta);
        }

        if (tablero.getBase() != null) dibujarEntidadImagen(tablero.getBase(), "/imagenes/base20x20.png");

        for (TanqueBridge e : tablero.getEnemigos()) {
            if (e.estaActivo()) dibujarTanque(e, false, 0);
        }

        var jugadores = tablero.getTanquesJugadores();
        if (!jugadores.isEmpty()) dibujarTanque(jugadores.get(0), true, 1);
        if (jugadores.size() > 1) dibujarTanque(jugadores.get(1), true, 2);

        for (Bala b : tablero.getBalas()) {
            if (b.estaActivo()) dibujarEntidadImagen(b, "/imagenes/Shot.png");
        }
        
        for (Bloque b : tablero.getBloques()) {
            if (!b.estaDestruido() && "forestBlock".equals(b.getSpriteKey()))
                dibujarEntidadImagen(b, "/imagenes/Forest20x20.png");
        }
    }

    private void dibujarTanque(TanqueBridge t, boolean esJugador, int indice) {
        double x = t.getCoordenada().getX();
        double y = t.getCoordenada().getY();
        Tamano tam = t.getTamano();
        double angulo = anguloPara(t.getDireccion());
        if (esJugador) {
            if (indice == 1) spriteJ1.dibujar(gc, x, y, tam.getAncho(), tam.getLargo(), angulo, parpadeo);
            else spriteJ2.dibujar(gc, x, y, tam.getAncho(), tam.getLargo(), angulo, parpadeo);
        } else {
            spriteEnemigo.dibujar(gc, x, y, tam.getAncho(), tam.getLargo(), angulo, parpadeo);
        }

    }

    private double anguloPara(Direccion direccion) {
        return switch (direccion) {
            case ARRIBA -> 0.0;
            case DERECHA -> 90.0;
            case ABAJO -> 180.0;
            case IZQUIERDA -> 270.0;
        };
    }

    private void dibujarEntidadImagen(Posicionable p, String ruta) {
        Image img = atlas.get(ruta);
        if (img == null) return;
        double x = p.getCoordenada().getX();
        double y = p.getCoordenada().getY();
        Tamano t = p.getTamano();
        gc.drawImage(img, x, y, t.getAncho(), t.getLargo());
    }

    public void superponerTexto(String texto) {
        gc.setFill(new Color(0, 0, 0, 0.6));
        gc.fillRect(0, 0, lienzo.getWidth(), lienzo.getHeight());
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(28));
        gc.fillText(texto, 140, 300);
    }
}
