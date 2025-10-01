package controladores;

import modelo.entidades.*;

import java.util.ArrayList;
import java.util.List;

public class ControladorJuego {
    private Reloj reloj;
    private Nivel nivel;
    private Tablero tablero;
    private List<Jugador> jugadores;
    private int cantJugadores;

    // flags de movimiento: [jugadorIndex 1..2][0:up,1:down,2:left,3:right]
    private final boolean[][] mov = new boolean[3][4];

    public void iniciar(int cantJugadores) {
        this.cantJugadores = Math.max(1, Math.min(2, cantJugadores));
        this.reloj = new Reloj();

        AppConfig app = new AppConfig(new BloquesModulo(), new PowerUpsModulo(), new NivelesConfig());
        CargadorNivelXML loader = app.crearCargadorNiveles();
        List<Nivel> niveles = loader.cargarNivelesDesdeXML();
        this.nivel = niveles.getFirst();

        this.jugadores = new ArrayList<>(this.cantJugadores);
        for (int i = 1; i <= this.cantJugadores; i++) this.jugadores.add(new Jugador(i));
        this.nivel.iniciar(this.jugadores);
        this.tablero = this.nivel.getTablero();
    }

    public void setMovimientoJugador(int indice, boolean up, boolean down, boolean left, boolean right) {
        if (indice < 1 || indice > 2) return;
        mov[indice][0] = up;
        mov[indice][1] = down;
        mov[indice][2] = left;
        mov[indice][3] = right;
    }

    public boolean dispararJugador(int indice) {
        if (tablero == null) return false;
        List<TanqueBridge> js = tablero.getTanquesJugadores();
        int idx = indice - 1;
        if (idx >= 0 && idx < js.size()) {
            return js.get(idx).disparar() != null;
        }
        return false;
    }

    private void moverJugadorSegunFlags(TanqueBridge t, int idx) {
        if (t == null) return;
        if (mov[idx][0]) { t.cambiarDireccion(Direccion.ARRIBA); t.mover(); }
        else if (mov[idx][1]) { t.cambiarDireccion(Direccion.ABAJO); t.mover(); }
        else if (mov[idx][2]) { t.cambiarDireccion(Direccion.IZQUIERDA); t.mover(); }
        else if (mov[idx][3]) { t.cambiarDireccion(Direccion.DERECHA); t.mover(); }
    }

    public void tick() {
        if (nivel == null || tablero == null) return;
        reloj.avanzar();

        List<TanqueBridge> js = tablero.getTanquesJugadores();
        if (!js.isEmpty()) moverJugadorSegunFlags(js.get(0), 1);
        if (js.size() > 1) moverJugadorSegunFlags(js.get(1), 2);

        // Actualiza spawn y tablero
        nivel.actualizar(reloj);
    }

    public Tablero getTablero() {
        return tablero;
    }

    public int getCantidadJugadores() {
        return cantJugadores;
    }

    public boolean hayDerrota() {
        return tablero != null && tablero.baseDestruida();
    }

    public boolean hayVictoria() {
        return tablero != null && !tablero.hayEnemigosVivos() && !tablero.haySpawnsPendientes();
    }

}
