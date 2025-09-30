package modelo.entidades;

import modelo.interfaces.ComportamientoDisparo;

public class Disparo implements ComportamientoDisparo {
    private final long cooldownMs;
    private long ahoraNanos;
    private long disponibleDesdeNanos;

    public Disparo(long cooldownMs) {
        this.cooldownMs = cooldownMs;
        this.ahoraNanos = 0L;
        this.disponibleDesdeNanos = 0L;
    }

    @Override
    public void prepararTick(Reloj reloj) {
        this.ahoraNanos = reloj.tiempoActualNanos();
    }

    @Override
    public boolean puedeDisparar(TanqueBridge tanque) {
        return (tanque.puedeDisparar() && ahoraNanos >= disponibleDesdeNanos);
    }

    @Override
    public Bala disparar(TanqueBridge tanque) {
        if (!puedeDisparar(tanque)) {
            return null;
        }
        disponibleDesdeNanos = ahoraNanos + cooldownMs * 1_000_000L;
        return new Bala(tanque.getCoordenada(), tanque.getDireccion(), tanque.getFuerzaDisparo(), tanque.getOrigenBala());
    }
}
