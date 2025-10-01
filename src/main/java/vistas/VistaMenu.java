package vistas;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;


public class VistaMenu {
    private final Scene escena;

    public VistaMenu(Runnable alIniciar1J, Runnable alIniciar2J, Runnable alSalir) {
        VBox raiz = new VBox(16);
        raiz.setPadding(new Insets(24));
        raiz.setAlignment(Pos.CENTER);

        Canvas lienzoLogo = new Canvas(320, 180);
        Image logo = cargarImagen("/imagenes/logo.png");
        var gc = lienzoLogo.getGraphicsContext2D();
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, lienzoLogo.getWidth(), lienzoLogo.getHeight());
        if (logo != null) gc.drawImage(logo, 0, 0, lienzoLogo.getWidth(), lienzoLogo.getHeight());
        Button b1 = new Button("Iniciar 1 Jugador");
        Button b2 = new Button("Iniciar 2 Jugadores");
        Button bx = new Button("Salir");
        b1.setMaxWidth(Double.MAX_VALUE);
        b2.setMaxWidth(Double.MAX_VALUE);
        bx.setMaxWidth(Double.MAX_VALUE);
        b1.setOnAction(e -> alIniciar1J.run());
        b2.setOnAction(e -> alIniciar2J.run());
        bx.setOnAction(e -> alSalir.run());

        raiz.getChildren().addAll(new StackPane(lienzoLogo), b1, b2, bx);
        this.escena = new Scene(raiz, 480, 360);
    }

    public Scene getEscena() {
        return escena;
    }

    private Image cargarImagen(String ruta) {
        try (var in = getClass().getResourceAsStream(ruta)) {
            if (in == null) return null;
            return new Image(in);
        } catch (Exception e) { return null; }
    }

}
