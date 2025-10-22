package modelo.entidades.powerUps;

import modelo.entidades.*;
import modelo.interfaces.*;
import vistas.sprites.IdSprite;

public class PowerUp implements Delimitable, Posicionable {
    public static final Tamano TAMANO = new Tamano(20, 20);

    protected final Coordenada coordenada;
    protected final Tamano tamano;
    private final PowerUpEfecto efecto;
    protected boolean activo;
    private final IdSprite spriteId;

    public PowerUp(Coordenada coordenada, PowerUpEfecto efecto, IdSprite spriteId) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.activo = true;
        this.efecto = efecto;
        this.spriteId = spriteId;
    }

    public boolean estaActivo() {
        return activo;
    }

    protected void consumir() {
        activo = false;
    }

    public void aplicar(TanqueBridge jugador, Tablero tablero, Reloj reloj) {
        if (estaActivo()) {
            efecto.aplicar(jugador, tablero, reloj);
            consumir();
        }
    }

    public IdSprite getSpriteId() {
        return spriteId;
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
