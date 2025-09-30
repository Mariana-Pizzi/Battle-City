package modelo.interfaces;

import modelo.entidades.Reloj;
import modelo.entidades.TanqueBridge;

public interface ComportamientoDefensa {
    void prepararTick(Reloj reloj);
    boolean puedeMoverse();
    void recibirDano(TanqueBridge tanque, int dano);
    void hacerInvulnerable(long ms, Reloj reloj);
    void congelar(Reloj reloj);
}
