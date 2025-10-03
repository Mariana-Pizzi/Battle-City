package modelo.entidades.PowerUps;

import modelo.entidades.*;
import modelo.interfaces.*;
import vistas.sprites.IdSprite;

public class PowerUp implements Delimitable, Colocable {
    public static final Tamano TAMANO = new Tamano(20, 20);

    protected Coordenada coordenada;
    protected Tamano tamano;
    private PowerUpEfecto efecto;
    protected boolean activo;
    private IdSprite spriteId;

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

    @Override
    public void colocarEn(Tablero tablero) {
        tablero.colocar(this);
    }

    @Override
    public void aceptar(Visitor visitor){
        visitor.visitarPowerUp(this);
    }
}
