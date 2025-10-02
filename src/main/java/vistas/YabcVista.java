package vistas;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import modelo.entidades.*;
import javafx.stage.Stage;
import java.util.List;
import java.util.Set;

public class YabcVista extends Group {
    private static final long ANIMATION_INTERVAL_NANOS = 180_000_000L;
    private final Canvas canvas;
    private final List<Vista> vistas;
    private final GestorSonido sonido;
    private final EntradaTeclado entrada;
    private final CartelEstadoVista cartelEstadoVista;

    public YabcVista(Stage ventana, YABC yabc) {
        sonido = new GestorSonido();
        Tablero tablero = yabc.getNivelActual().getTablero();
        SpriteRepositorio repositorio = new SpriteRepositorio();

        long ticks = System.nanoTime() / ANIMATION_INTERVAL_NANOS;

        cartelEstadoVista = new CartelEstadoVista(yabc.getEstado(), Tablero.ANCHO, Tablero.ALTO);
        vistas = List.of(
                new BaseVista(tablero.getBase(), repositorio),
                new EnemigosVista(tablero.getEnemigos()),
                new JugadoresVista(tablero.getTanquesJugadores(), repositorio, ticks),
                new PowerUpVista(tablero.getPowerUp(), repositorio),
                new BloquesVista(tablero.getBloques()),
                new BalasVista(tablero.getBalas()),
                new CuadroInformativoVista(tablero.getTanquesJugadores(), tablero.getEnemigos()),
                cartelEstadoVista
        );

        canvas = new Canvas(Tablero.ANCHO, Tablero.ALTO);
        getChildren().add(canvas);

        var escena = new Scene(this, canvas.getWidth(), canvas.getHeight(), Color.BLACK);
        this.entrada = new EntradaTeclado(escena);

        canvas.setFocusTraversable(true);
        canvas.requestFocus();

        ventana.setScene(escena);
        ventana.show();
    }

    public Set<KeyCode> getTeclasPresionadas() {
        return entrada.getTeclasPresionadas();
    }

    public Set<KeyCode> consumirTeclasRecienPresionadas() {
        return entrada.consumirTeclasRecienPresionadas();
    }

    public void actualizarEstado(Estado estado) {
        cartelEstadoVista.setEstado(estado);
    }

    public void reproducirSonidos(List<EventoSonido> eventos) {
        for (EventoSonido evento : eventos) {
            sonido.reproducir(evento);
        }
    }

    public void renderizar() {
        var gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
        for (var vista : vistas) {
            vista.renderizar(gc);
        }
    }

    public void iniciarAudio() {
        sonido.iniciarMusicaEnBucle();
    }

    public void detenerAudio() {
        sonido.detenerMusica();
    }
}