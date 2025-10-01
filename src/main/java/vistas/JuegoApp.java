package vistas;

import controladores.ControladorJuego;
import javafx.application.Application;
import javafx.stage.Stage;

public class JuegoApp extends Application {
    private Stage escenario;
    private VistaMenu menuVista;
    private VistaJuego juegoVista;

    @Override
    public void start(Stage escenario) {
        this.escenario = escenario;
        this.escenario.setTitle("YABC - Yet Another Battle City");
        this.escenario.setResizable(false);

        this.menuVista = new VistaMenu(
                () -> iniciarJuego(1),
                () -> iniciarJuego(2),
                () -> escenario.close()
        );
        escenario.setScene(menuVista.getEscena());
        escenario.show();
    }

    private void iniciarJuego(int cantidadJugadores) {
        var controlador = new ControladorJuego();
        controlador.iniciar(cantidadJugadores);
        this.juegoVista = new VistaJuego(controlador, () -> {
            escenario.setScene(menuVista.getEscena());
        });
        escenario.setScene(juegoVista.getEscena());
        juegoVista.iniciar();
    }

    public static void main(String[] args) { launch(args); }
}
