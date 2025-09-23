package modelo.interfaces;

import modelo.entidades.Reloj;
import modelo.entidades.Tablero;
import modelo.entidades.TanqueEnemigo;

public interface ComportamientoIA {
    void actualizar(TanqueEnemigo tanque, Reloj reloj, Tablero tablero);
}
