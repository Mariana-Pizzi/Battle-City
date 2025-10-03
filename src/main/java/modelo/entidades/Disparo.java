package modelo.entidades;

import modelo.interfaces.ComportamientoDisparo;

public class Disparo implements ComportamientoDisparo {
    private final long cooldownMs;
    private long ahoraNanos;
    private long disponibleDesdeNanos;
    private FabricaDeBalas fabrica;

    public Disparo(long cooldownMs) {
        this.cooldownMs = cooldownMs;
        this.ahoraNanos = 0L;
        this.disponibleDesdeNanos = 0L;
        this.fabrica = new FabricaDeBalas();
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
        return fabrica.crearDesde(tanque);
    }
}
