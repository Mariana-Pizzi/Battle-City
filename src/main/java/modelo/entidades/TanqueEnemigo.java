package modelo.entidades;

import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.Actualizable;
import modelo.interfaces.ComportamientoIA;
import modelo.interfaces.Posicionable;
import modelo.interfaces.Visitor;

public abstract class TanqueEnemigo extends Tanque implements Posicionable, Actualizable {
    protected long cooldownDisparoMs;
    protected ComportamientoIA ia;


    public TanqueEnemigo(Coordenada coordenada, int vida, ComportamientoIA ia) {
        super(coordenada, vida);
        this.cooldownDisparoMs = 2000;
        this.ia = ia;
    }


    protected void setCooldownDisparoMs(long ms) { this.cooldownDisparoMs = Math.max(0, ms); }
    protected void setVelocidadPxPorFrame(int px) { this.velocidadPx = px; }

    @Override
    protected Bala crearBala() {
        return new Bala(getCoordenada(), direccion, fuerzaDisparo, OrigenBala.ENEMIGO);
    }

    @Override
    public void aceptar(Visitor visitor) {
        if (visitor == null){
            throw new VisitorNuloError();
        }
        visitor.visitarTanqueEnemigo(this);
    }

    @Override
    public void actualizar(Reloj reloj) {
        ia.renovarComportamiento(this,reloj);
    }
}
