package modelo.entidades;

import modelo.interfaces.Entidad;
import modelo.interfaces.Transitable;
import modelo.interfaces.TerrenoStrategy;
import modelo.interfaces.RegistroTablero;

public class Spawn implements Entidad {
    public static final Tamano TAMANO = new Tamano(20,20);

    private Coordenada coordenada;
    private Tamano tamano;
    private int contVentana;
    private long ventanaInicioNanos;

    public Spawn(Coordenada coordenada) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.contVentana = 0;
        this.ventanaInicioNanos = 0;
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {
        return tamano;
    }

    @Override
    public Rect delimitador() {
        return new Rect(coordenada, tamano);
    }

    @Override
    public void aceptar(RegistroTablero registro) {
        registro.registrar(this);
    }

    public void intentarSpawnear(Tablero tablero, Reloj reloj, Runnable crearYRegistrarEnemigo) {
        long ahora = reloj.tiempoActualNanos();
        if (ventanaInicioNanos == 0 || (ahora - ventanaInicioNanos) > 60_000_000_000L) {
            ventanaInicioNanos = ahora; contVentana = 0;
        }
        if (contVentana >= 10) return;
        crearYRegistrarEnemigo.run();
        contVentana++;
    }
}
