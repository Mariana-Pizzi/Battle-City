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

    public void renderizar() {
        var gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
        for (var vista : vistas) {
            vista.renderizar(gc);
        }
    }
/*
    public void playSound(Event event) {
        sfx.play(event);
    }

 */

}





/*
public class YabcVista {
    private final YabcControlador controlador;
    private final Runnable alSalirAlMenu;
    private final Scene escena;
    private final Canvas lienzo;
    private final Renderizador renderizador;
    private EntradaTeclado entradaTeclado;
    private AnimationTimer temporizador;
    private GestorSonido sonido;
    private int enemigosPrevios;
    private int ladrillosDestruidosPrevios;
    private boolean baseDestruidaPrevia;

    public YabcVista(YabcControlador controlador, Runnable alSalirAlMenu) {
        this.controlador = controlador;
        this.alSalirAlMenu = alSalirAlMenu;
        this.lienzo = new Canvas(800, 600);
        this.renderizador = new Renderizador(lienzo);
        BorderPane raiz = new BorderPane(new StackPane(lienzo));
        raiz.setStyle("-fx-background-color: black;");
        this.escena = new Scene(raiz, 800, 600, Color.BLACK);
        instalarManejadoresDeEntrada();
        this.lienzo.setFocusTraversable(true);
        this.escena.getRoot().requestFocus();
        this.enemigosPrevios = -1;
        this.ladrillosDestruidosPrevios = 0;
        this.baseDestruidaPrevia = false;
    }
    public Scene getEscena() {
        return escena;
    }

    public void iniciar() {
        sonido().iniciarMusicaEnBucle();
        if (temporizador != null) temporizador.stop();
        temporizador = new AnimationTimer() { @Override public void handle(long ahora) { actualizar(); } };
        temporizador.start();
    }

    public void detener() {
        if (temporizador != null) temporizador.stop();
        sonido().detenerMusica();
    }

    private void instalarManejadoresDeEntrada() {
        this.entradaTeclado = new EntradaTeclado(escena,
                () -> { if (controlador.dispararJugador(1)) sonido().reproducirDisparo(); },
                () -> { if (controlador.dispararJugador(2)) sonido().reproducirDisparo(); },
                () -> { detener(); alSalirAlMenu.run(); }
        );
    }

    private void actualizar() {
        long ahora = System.nanoTime();
        renderizador.avanzarAnimacion(ahora);
        entradaTeclado.actualizarMovimiento(controlador);
        controlador.tick();
        renderizar();
        detectarEventosYSonidos();
        verificarTerminos();
    }

    private void detectarEventosYSonidos() {
        var tablero = controlador.getTablero();
        if (tablero == null) return;

        int vivos = 0;
        for (TanqueBridge e : tablero.getEnemigos())
            if (e.estaActivo()) vivos++;
        if (enemigosPrevios >= 0 && vivos < enemigosPrevios) sonido().reproducirExplosionTanque();
        enemigosPrevios = vivos;

        int ladrillosDestruidos = 0;
        for (Bloque b : tablero.getBloques())
            if ("brickBlock".equals(b.getSpriteKey()) && b.estaDestruido()) ladrillosDestruidos++;
        if (ladrillosDestruidos > ladrillosDestruidosPrevios) sonido().reproducirImpactoLadrillo();
        ladrillosDestruidosPrevios = ladrillosDestruidos;

        boolean baseDestruida = tablero.getBase() != null && tablero.getBase().estaDestruida();
        if (!baseDestruidaPrevia && baseDestruida) sonido().reproducirExplosionBase();
        baseDestruidaPrevia = baseDestruida;
    }

    private void renderizar() {
        renderizador.limpiar();
        renderizador.renderizar(controlador.getTablero());
    }

    private void verificarTerminos() {
        boolean derrota = controlador.hayDerrota();
        boolean victoria = controlador.hayVictoria();
        if (derrota || victoria) {
            if (derrota) sonido().reproducirExplosionBase();
            renderizador.superponerTexto((derrota ? "DERROTA" : "VICTORIA") + " - ESC para menú");
        }
    }

    private GestorSonido sonido() {
        if (sonido == null) sonido = new GestorSonido();
        return sonido;
    }
}

 */
