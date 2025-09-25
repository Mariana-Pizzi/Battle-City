package modelo.entidades;

import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.Colocable;
import modelo.interfaces.Entidad;
import modelo.interfaces.Visitor;

public class Spawn implements Entidad, Colocable {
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

    public void intentarSpawnear(Tablero tablero, Reloj reloj, Runnable crearYRegistrarEnemigo) {
        long ahora = reloj.tiempoActualNanos();
        if (ventanaInicioNanos == 0 || (ahora - ventanaInicioNanos) > 60_000_000_000L) {
            ventanaInicioNanos = ahora; contVentana = 0;
        }
        if (contVentana >= 10) return;
        crearYRegistrarEnemigo.run();
        contVentana++;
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
    public void aceptar(Visitor visitor) {
        if (visitor == null){
            throw new VisitorNuloError();
        }
        visitor.visitarSpawn(this);
    }

    @Override
    public void colocarEn(Tablero tablero) {
        aceptar(tablero);
    }

}
