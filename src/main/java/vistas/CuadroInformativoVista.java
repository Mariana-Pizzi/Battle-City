package vistas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import modelo.entidades.Tablero;
import modelo.entidades.TanqueBridge;

import java.util.List;

public class CuadroInformativoVista extends Vista{
    private List<TanqueBridge> jugadores;
    private List<TanqueBridge> enemigos;

    public CuadroInformativoVista(List<TanqueBridge> jugadores, List<TanqueBridge> enemigos) {
        this.jugadores = jugadores;
        this.enemigos = enemigos;
    }

    public void renderizar(GraphicsContext gc) {
        Font cuadroInformativo = Font.font("Consolas", FontWeight.BOLD, 16);
        gc.setFill(Color.rgb(230, 230, 230));
        gc.setFont(cuadroInformativo);

        for (int i = 0; i < jugadores.size(); i++) {
            TanqueBridge tanque = jugadores.get(i);
            int vidas = tanque.getVida();
            gc.fillText("J" + (i + 1) + " vidas: " + vidas, 16, 50 + i * 24);
        }

        long enemigosRestantes = enemigos.stream()
                .filter(TanqueBridge::estaActivo)
                .count();
        gc.fillText("Enemigos: " + enemigosRestantes, 16, 50 + jugadores.size() * 24);
    }
}
