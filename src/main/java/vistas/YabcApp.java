package vistas;

import controladores.YabcControlador;
import javafx.application.Application;
import javafx.stage.Stage;
import modelo.entidades.YABC;

public class YabcApp extends Application {
    private YabcControlador controlador;
    private Stage escenario;
    private MenuVista menuVista;
    /*
    private VistaJuego juegoVista;

     */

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
        escenario.setScene(menuVista.getEscena());
        escenario.show();
    }

    private void iniciarJuego(int cantidadJugadores) {
        var yabc = new YABC(cantidadJugadores);
        var vista = new YabcVista(escenario, yabc);
        this.controlador = new YabcControlador(yabc, vista, escenario);
        controlador.empezar();

    }

    public static void main(String[] args) {
        Application.launch();
    }
}
