package vistas;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;

public class MenuVista {
    private final Scene escena;

    public MenuVista(Runnable alIniciar1J, Runnable alIniciar2J, Runnable alSalir) {
        VBox raiz = new VBox(16);
        raiz.setPadding(new Insets(24));
        raiz.setAlignment(Pos.CENTER);
        raiz.setStyle("-fx-background-color: linear-gradient(#c9184a, #E95A77);");

        ImageView logo = crearLogoView();

        Button b1 = crearButton("Iniciar 1 Jugador");
        Button b2 = crearButton("Iniciar 2 Jugadores");
        Button bx = crearButton("Salir");

        b1.setMaxWidth(Double.MAX_VALUE);
        b2.setMaxWidth(Double.MAX_VALUE);
        bx.setMaxWidth(Double.MAX_VALUE);

        b1.setOnAction(e -> alIniciar1J.run());
        b2.setOnAction(e -> alIniciar2J.run());
        bx.setOnAction(e -> alSalir.run());
        raiz.getChildren().addAll(logo, b1, b2, bx);
        this.escena = new Scene(raiz, 800, 600);
    }


    private Button crearButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(260);
        button.setFocusTraversable(false);
        button.setStyle("-fx-background-color: #ffcad4; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 6px;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #B5EAEA; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 6px;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: #ffcad4; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 6px;"));
        return button;
    }

    private ImageView crearLogoView() {
        var resource = getClass().getResource("/imagenes/logo.png");
        ImageView view = new ImageView(new Image(resource.toExternalForm(), true));
        view.setFitWidth(360);
        view.setPreserveRatio(true);

        view.setSmooth(true);
        return view;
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
