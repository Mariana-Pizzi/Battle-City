package modelo.entidades;

import modelo.interfaces.ComportamientoDefensa;

public class DefensaJugador implements ComportamientoDefensa {
    private static final long CONGELACION_MS = 1500;
    private long invulnerableHastaNanos;
    private long congeladoHastaNanos;
    private boolean invulnerableTick;
    private boolean congeladoTick;

    public DefensaJugador() {
        invulnerableTick = false;
        congeladoTick = false;
        invulnerableHastaNanos = 0;
        congeladoHastaNanos = 0;
    }

    @Override
    public void prepararTick(Reloj reloj) {
        long ahora = reloj.tiempoActualNanos();
        invulnerableTick = (ahora < invulnerableHastaNanos);
        congeladoTick = (ahora < congeladoHastaNanos);
    }

    @Override
    public boolean puedeMoverse() {
        return !congeladoTick;
    }

    @Override
    public void recibirDano(TanqueBridge t, int dano) {
        if (!invulnerableTick) {
            t.quitarVida(dano);
        }
    }

    @Override
    public void hacerInvulnerable(long ms, Reloj reloj) {
        long hasta = reloj.tiempoActualNanos() + ms * 1_000_000L;
        if (hasta > invulnerableHastaNanos) {
            invulnerableHastaNanos = hasta;
        }
    }

    @Override
    public void congelar(Reloj reloj) {
        long hasta = reloj.tiempoActualNanos() + CONGELACION_MS * 1_000_000L;
        if (hasta > congeladoHastaNanos) {
            congeladoHastaNanos = hasta;
        }
    }

}
