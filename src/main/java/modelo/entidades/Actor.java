package modelo.entidades;

import modelo.excepciones.NumeroNegativoActorError;

public abstract class Actor {
    private double posicionX;
    private double posicionY;
    private int ancho;
    private int alto;

    protected Actor(double posicionX, double posicionY, int ancho, int alto) {
        if(ancho < 0 || alto < 0){
            throw new NumeroNegativoActorError("El ancho o alto de la entidad es invalida");
        }
        this.posicionX = posicionX;
        this.posicionY = posicionY;
        this.ancho = ancho;
        this.alto = alto;
    }

    public double getPosicionX() {
        return posicionX;
    }

    public double getPosicionY() {
        return posicionY;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public boolean colicionaCon(Actor otroActor){
        return this.posicionX < otroActor.posicionX + otroActor.ancho &&
                this.posicionX + this.ancho > otroActor.posicionX &&
                this.posicionY < otroActor.posicionY + otroActor.alto &&
                this.posicionY + this.alto > otroActor.posicionY;
    }
}
