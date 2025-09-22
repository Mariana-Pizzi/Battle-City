package modelo.entidades;

import modelo.excepciones.ActorNuloError;
import modelo.excepciones.CoordenadaNulaError;
import modelo.excepciones.TamanoNuloError;
import modelo.interfaces.Entidad;
import modelo.interfaces.Transitable;
import modelo.interfaces.TerrenoStrategy;
import modelo.interfaces.RegistroTablero;


public abstract class Actor implements Entidad, Transitable {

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
        return this.delimitador().intersecta(otroActor.delimitador());
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {return tamano;}

    @Override
    public Rect delimitador() {
        return new Rect(coordenada, tamano);
    }

    @Override
    public abstract boolean permitePasoCon(TerrenoStrategy strategy);

}
