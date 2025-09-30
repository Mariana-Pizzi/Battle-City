package modelo.interfaces;

import modelo.entidades.Reloj;
import modelo.entidades.TanqueBridge;

public interface ComportamientoIA {
    void renovarComportamiento(TanqueBridge tanque, Reloj reloj);
}
