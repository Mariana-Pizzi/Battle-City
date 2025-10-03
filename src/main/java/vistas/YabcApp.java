package vistas;

import controladores.ResultadoNivel;
import controladores.YabcControlador;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import modelo.entidades.YABC;

public class YabcApp extends Application {
    private YabcControlador controlador;
    private Stage escenario;
    private MenuVista menuVista;
    private YABC yabc;
    private YabcVista yabcVista;

    @Override
    public void start(Stage escenario) {
        this.escenario = escenario;
        this.escenario.setTitle("YABC - Yet Another Battle City");
        this.escenario.setResizable(false);

        this.menuVista = new MenuVista(
                () -> iniciarJuego(1),
                () -> iniciarJuego(2),
                () -> escenario.close()
        );
        mostrarMenu();
    }

    private void mostrarMenu() {
        Runnable accion = () -> {
            if (controlador != null) {
                controlador.parar();
            }
            controlador = null;
            yabc = null;
            yabcVista = null;
            escenario.setScene(menuVista.getEscena());
            if (menuVista.getEscena().getRoot() != null) {
                menuVista.getEscena().getRoot().requestFocus();
            }
            escenario.show();
        };
        if (Platform.isFxApplicationThread()) {
            accion.run();
        } else {
            Platform.runLater(accion);
        }
    }

    private void manejarFinPartida(ResultadoNivel resultado) {
        Runnable accion = () -> {
            switch (resultado) {
                case NIVEL_CUMPLIDO -> continuarConSiguienteNivel();
                case DERROTA, VICTORIA_FINAL -> mostrarMenu();
            }
        };
        if (Platform.isFxApplicationThread()) {
            accion.run();
        } else {
            Platform.runLater(accion);
        }
    }

    private void continuarConSiguienteNivel() {
        if (yabc == null) {
            mostrarMenu();
            return;
        }
        controlador = null;
        yabcVista = null;
        yabc.avanzarAlSiguienteNivel();
        yabcVista = new YabcVista(escenario, yabc);
        controlador = new YabcControlador(yabc, yabcVista, escenario, this::manejarFinPartida);
        controlador.empezar();
    }

    private void iniciarJuego(int cantidadJugadores) {
        yabc = new YABC(cantidadJugadores);
        yabcVista = new YabcVista(escenario, yabc);
        controlador = new YabcControlador(yabc, yabcVista, escenario, this::manejarFinPartida);
        controlador.empezar();
    }

    public static void main(String[] args) {
        Application.launch();
    }
}
