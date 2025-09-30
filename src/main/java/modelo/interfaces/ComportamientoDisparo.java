package modelo.interfaces;

import modelo.entidades.Bala;
import modelo.entidades.Reloj;
import modelo.entidades.TanqueBridge;

public interface ComportamientoDisparo {
    void prepararTick(Reloj reloj);
    boolean puedeDisparar(TanqueBridge tanque);
    Bala disparar(TanqueBridge tanque);
}
