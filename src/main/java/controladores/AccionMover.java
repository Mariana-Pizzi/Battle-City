package controladores;

import modelo.entidades.*;

import java.util.List;

public class AccionMover implements Accion {
    private int jugador;
    private Direccion direccion;

    public AccionMover(int jugador, Direccion direccion) {
        this.jugador = jugador;
        this.direccion = direccion;
    }

    @Override
    public void aplicar(YABC yabc) {
        Nivel nivel = yabc.getNivelActual();
        Tablero tablero = nivel.getTablero();
        List<TanqueBridge> jugadores = tablero.getTanquesJugadores();
        if (jugador < 0 || jugador >= jugadores.size()) {
            return;
        }
        TanqueBridge tanque = jugadores.get(jugador);
        if (tanque == null || !tanque.estaActivo()) {
            return;
        }
        tanque.cambiarDireccion(direccion);
        tanque.mover();
    }
}
