package modelo.entidades;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class Reloj {
    private long instanteAnteriorNanos;
    private double ultimoDeltaMs;
    private NavigableMap<Long, Map<Long, Runnable>> tareasPorTiempo;
    private Map<Long, Long> idAInstante;
    private AtomicLong generadorIds;

    public Reloj() {
        this.instanteAnteriorNanos = System.nanoTime();
        this.ultimoDeltaMs = 0;
        this.tareasPorTiempo = new TreeMap<>();
        this.idAInstante = new HashMap<>();
        this.generadorIds = new AtomicLong(1);
    }

    public void avanzar() {
        long ahora = System.nanoTime();
        ultimoDeltaMs = (ahora - instanteAnteriorNanos) / 1e6;

        while (!tareasPorTiempo.isEmpty() && tareasPorTiempo.firstKey() <= ahora) {
            Map.Entry<Long, Map<Long, Runnable>> entry = tareasPorTiempo.pollFirstEntry();
            if (entry == null) break;
            Map<Long, Runnable> bucket = entry.getValue();
            for (Map.Entry<Long, Runnable> e : bucket.entrySet()) {
                long id = e.getKey();
                Runnable r = e.getValue();
                idAInstante.remove(id);
                try { r.run(); } catch (Throwable ignored) { }
            }
        }
        instanteAnteriorNanos = ahora;
    }

    public double milisDesdeUltimoAvance() { return ultimoDeltaMs; }
    public long tiempoActualNanos() { return System.nanoTime(); }
}
