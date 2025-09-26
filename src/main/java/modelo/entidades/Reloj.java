package modelo.entidades;

public class Reloj {
    private long instanteAnteriorNanos;
    private double ultimoDeltaMs;

    public Reloj() {
        this.instanteAnteriorNanos = System.nanoTime();
        this.ultimoDeltaMs = 0;
    }

    public void avanzar() {
        long ahora = System.nanoTime();
        ultimoDeltaMs = (ahora - instanteAnteriorNanos) / 1e6;
        instanteAnteriorNanos = ahora;
    }

    public double milisDesdeUltimoAvance() { return ultimoDeltaMs; }
    public long tiempoActualNanos() { return System.nanoTime(); }
}
