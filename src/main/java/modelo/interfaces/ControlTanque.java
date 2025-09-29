package modelo.interfaces;

import modelo.entidades.Bala;
import modelo.entidades.OrigenBala;
import modelo.entidades.Reloj;
import modelo.entidades.TanqueBridge;

public interface ControlTanque {
    void prepararTick(Reloj reloj);
    void mover(TanqueBridge t);
    Bala intentarDisparar(TanqueBridge t);
    void actualizarIA(TanqueBridge t, Reloj reloj);
    OrigenBala origenBala();
    void recibirDano(TanqueBridge t, int dano);
    void hacerInvulnerable(long ms, Reloj r);
    void congelar(Reloj r);
}
