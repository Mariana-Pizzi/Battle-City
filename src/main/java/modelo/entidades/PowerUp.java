package modelo.entidades;

import modelo.interfaces.Delimitable;
import modelo.interfaces.Posicionable;
import modelo.interfaces.PowerUpEfecto;

public class PowerUp implements Posicionable, Delimitable{
    public static final Tamano TAMANO = new Tamano(20, 20);

    protected Coordenada coordenada;
    protected Tamano tamano;
    private PowerUpEfecto efecto;
    protected boolean activo;

    public PowerUp(Coordenada coordenada, PowerUpEfecto efecto) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.activo = true;
        this.efecto = efecto;
    }

    public boolean estaActivo() {
        return activo;
    }

    protected void consumir() {
        activo = false;
    }

    public void aplicar(TanqueJugador jugador, Tablero tablero, Reloj reloj) {
        if (estaActivo()) {
            efecto.aplicar(jugador, tablero, reloj);
            consumir();
        }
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
    public Rect delimitar() {
        return new Rect(coordenada, tamano);
    }
}
