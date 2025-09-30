package modelo.interfaces;

import modelo.entidades.Reloj;
import modelo.entidades.Tablero;
import modelo.entidades.TanqueBridge;

public interface PowerUpEfecto {
    void aplicar(TanqueBridge jugador, Tablero tablero, Reloj reloj);
}
