package controladores;

import modelo.entidades.Nivel;
import modelo.entidades.Tablero;
import modelo.entidades.TanqueBridge;
import modelo.entidades.YABC;

import java.util.List;

public class AccionDisparar implements Accion {
    private int jugador;

    public AccionDisparar(int jugador) {
        this.jugador = jugador;
    }

    @Override
    public void aplicar(YABC yabc){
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
        tanque.disparar();
    }
}
