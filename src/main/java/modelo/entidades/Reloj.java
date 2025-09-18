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

    // Programa una acción para ejecutarse dentro de N milisegundos. Devuelve un id para cancelar.
    public long programarDentroDeMs(Runnable accion, long demoraMs) {
        long cuando = System.nanoTime() + Math.max(0, demoraMs) * 1_000_000L;
        return programarParaNanos(accion, cuando);
    }

    // Programa una acción para un instante específico (nanos). Devuelve un id para cancelar. */
    public long programarParaNanos(Runnable accion, long instanteNanos) {
        long id = generadorIds.getAndIncrement();
        tareasPorTiempo
                .computeIfAbsent(instanteNanos, k -> new LinkedHashMap<>())
                .put(id, accion);
        idAInstante.put(id, instanteNanos);
        return id;
    }

    // Cancela una acción previamente programada. Devuelve true si se canceló. */
    public boolean cancelar(long idTarea) {
        Long instante = idAInstante.remove(idTarea);
        if (instante == null) return false;
        Map<Long, Runnable> bucket = tareasPorTiempo.get(instante);
        if (bucket == null) return false;
        boolean ok = bucket.remove(idTarea) != null;
        if (bucket.isEmpty()) tareasPorTiempo.remove(instante);
        return ok;
    }

}
