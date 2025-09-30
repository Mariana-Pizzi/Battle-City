package modelo.entidades;

import modelo.interfaces.ComportamientoDefensa;

public class DefensaEnemigo implements ComportamientoDefensa {
    @Override
    public void prepararTick(Reloj r) {}

    @Override
    public boolean puedeMoverse() {
        return true;
    }

    @Override
    public void recibirDano(TanqueBridge t, int dano) {
        t.quitarVida(dano);
    }

    @Override
    public void hacerInvulnerable(long ms, Reloj r) {}

    @Override
    public void congelar(Reloj r) {}
}
