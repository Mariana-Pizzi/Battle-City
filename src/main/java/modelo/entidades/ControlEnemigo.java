package modelo.entidades;

import modelo.interfaces.*;

public class ControlEnemigo implements ControlTanque {
    private ComportamientoMovimiento movimiento;
    private ComportamientoDisparo disparo;
    private IAEstadoSimple ia;
    private ComportamientoDefensa defensa;

    public ControlEnemigo(ComportamientoMovimiento mov, ComportamientoDisparo disp) {
        this.movimiento = mov;
        this.disparo = disp;
        this.ia = new IAEstadoSimple();
        this.defensa = new DefensaEnemigo();
    }

    @Override
    public void prepararTick(Reloj r) {
        defensa.prepararTick(r);
        disparo.prepararTick(r);
    }

    @Override
    public void mover(TanqueBridge t) {
        if (defensa.puedeMoverse()) movimiento.mover(t);
    }

    @Override
    public Bala intentarDisparar(TanqueBridge t) {
        Bala b = disparo.disparar(t);
        if (b != null) t.setBalaActivaYPendiente(b);
        return b;
    }

    @Override
    public void actualizarIA(TanqueBridge t, Reloj r) {
        ia.renovarComportamiento(t, r);
    }

    @Override public OrigenBala origenBala() {
        return OrigenBala.ENEMIGO;
    }

    @Override
    public void recibirDano(TanqueBridge t, int dano) {
        defensa.recibirDano(t, dano);
    }

    @Override
    public void hacerInvulnerable(long ms, Reloj r) {}

    @Override
    public void congelar(Reloj r) {}

}
