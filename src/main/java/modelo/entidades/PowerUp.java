package modelo.entidades;

import modelo.interfaces.Delimitable;
import modelo.interfaces.Posicionable;

public abstract class PowerUp implements Posicionable, Delimitable{
    public static final Tamano TAMANO = new Tamano(20, 20);

    protected Coordenada coordenada;
    protected Tamano tamano;
    protected boolean activo;

    public PowerUp(Coordenada coordenada){
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.activo = true;
    }

    public boolean estaActivo() {
        return activo;
    }

    protected void consumir() {
        activo = false;
    }

    public abstract void aplicar(TanqueJugador jugador, Tablero tablero, Reloj reloj);

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {
        return tamano;
    }

    @Override
    public Rect delimitar() {
        return new Rect(coordenada, tamano);
    }
}
