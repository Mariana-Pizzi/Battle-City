package modelo.entidades;

import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.ComportamientoIA;
import modelo.interfaces.Posicionable;
import modelo.interfaces.Visitor;

public abstract class TanqueEnemigo extends Tanque implements Posicionable {
    protected long cooldownDisparoMs;
    protected ComportamientoIA ia;


    public TanqueEnemigo(Coordenada coordenada, int vida, ComportamientoIA ia) {
        super(coordenada, vida);
        this.cooldownDisparoMs = 2000;
        this.ia = ia;
    }

    public void actualizarIa(Reloj reloj, Tablero tablero) {
        ia.actualizar(this, reloj, tablero);
    }

    protected void setCooldownDisparoMs(long ms) { this.cooldownDisparoMs = Math.max(0, ms); }
    protected void setVelocidadPxPorFrame(int px) { this.velocidadPx = px; }

    @Override
    public void aceptar(Visitor visitor) {
        if (visitor == null){
            throw new VisitorNuloError();
        }
        visitor.visitarTanqueEnemigo(this);
    }
}
