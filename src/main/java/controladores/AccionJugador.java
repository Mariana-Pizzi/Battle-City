package controladores;

import modelo.entidades.Tablero;
import modelo.entidades.TanqueBridge;
import modelo.entidades.YABC;

import java.util.List;

abstract class AccionJugador implements Accion {
    protected TanqueBridge jugadorActivo(YABC yabc, int indice) {
        if (yabc == null) {
            return null;
        }
        Tablero tablero = yabc.getNivelActual().getTablero();
        List<TanqueBridge> jugadores = tablero.getTanquesJugadores();
        if (indice < 0 || indice >= jugadores.size()) {
            return null;
        }
        TanqueBridge tanque = jugadores.get(indice);
        return (tanque != null && tanque.estaActivo()) ? tanque : null;
    }
}
