package modelo.interfaces;

import modelo.entidades.Reloj;
import modelo.entidades.Tablero;
import modelo.entidades.TanqueEnemigo;

public interface ComportamientoIA {
    void renovarComportamiento(TanqueEnemigo tanque, Reloj reloj);
}
