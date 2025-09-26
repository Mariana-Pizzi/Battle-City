package modelo.interfaces;

import modelo.entidades.Reloj;
import modelo.entidades.Tablero;
import modelo.entidades.TanqueJugador;

public interface PowerUpEfecto {
    void aplicar(TanqueJugador jugador, Tablero tablero, Reloj reloj);
}
