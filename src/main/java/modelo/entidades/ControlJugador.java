package modelo.entidades;

import modelo.interfaces.ComportamientoDefensa;
import modelo.interfaces.ComportamientoDisparo;
import modelo.interfaces.ComportamientoMovimiento;
import modelo.interfaces.ControlTanque;

public class ControlJugador implements ControlTanque {
    private ComportamientoMovimiento movimiento;
    private ComportamientoDisparo disparo;
    private ComportamientoDefensa defensa;

    public ControlJugador(ComportamientoMovimiento movimiento, ComportamientoDisparo disparo, ComportamientoDefensa defensa) {
        this.movimiento = movimiento;
        this.disparo = disparo;
        this.defensa = defensa;
    }

    @Override
    public void prepararTick(Reloj reloj) {
        defensa.prepararTick(reloj);
        disparo.prepararTick(reloj);
    }

    @Override
    public void mover(TanqueBridge tanque){
        if (defensa.puedeMoverse()) {
            movimiento.mover(tanque.getCoordenada(), tanque.getDireccion(), tanque.getVelocidadPx());
        }
    }

    @Override
    public Bala intentarDisparar(TanqueBridge t) {
        Bala bala = disparo.disparar(t);
        if (bala != null) {
            t.setBalaActivaYPendiente(bala);
        }
        return bala;
    }

    @Override
    public void actualizarIA(TanqueBridge t, Reloj reloj) {}

    @Override
    public OrigenBala origenBala() {
        return OrigenBala.JUGADOR;
    }

    @Override
    public void hacerInvulnerable(long ms, Reloj r) {
        defensa.hacerInvulnerable(ms, r);
    }

    @Override
    public void congelar(Reloj r) {
        defensa.congelar(r);
    }

    @Override
    public void recibirDano(TanqueBridge t, int dano) {
        defensa.recibirDano(t, dano);
    }
}
