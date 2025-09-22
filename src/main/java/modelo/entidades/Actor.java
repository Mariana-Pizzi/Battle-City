package modelo.entidades;

import modelo.excepciones.ActorNuloError;
import modelo.excepciones.CoordenadaNulaError;
import modelo.excepciones.TamanoNuloError;
import modelo.interfaces.Entidad;

public abstract class Actor implements Entidad {

    private Tamano tamano;
    private Coordenada coordenada;

    protected Actor(Coordenada coordenada, Tamano tamano) {
        if(coordenada == null){
            throw new CoordenadaNulaError();
        }
        if (tamano == null){
            throw new TamanoNuloError();
        }
        this.coordenada = coordenada;
        this.tamano = tamano;

    }

    protected boolean colicionaCon(Actor otroActor){
        if (otroActor == null){
            throw new ActorNuloError();
        }
        return this.hitbox().intersecta(otroActor.hitbox());
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {return tamano;}

    @Override
    public Rect hitbox() {
        return new Rect(coordenada, tamano);
    }


    protected abstract boolean bloqueadoPorAgua();
    protected abstract boolean bloqueadoPorAcero();
    protected abstract boolean bloqueadoPorLadrillo();

}
