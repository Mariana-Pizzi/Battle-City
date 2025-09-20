package modelo.entidades;

import modelo.excepciones.ActorNuloError;
import modelo.excepciones.CoordenadaNulaError;
import modelo.excepciones.TamanoNuloError;
import modelo.interfaces.Entidad;

public abstract class Actor implements Entidad {

    private Tamano tamano;
    private Coordenada coordenada;
    private int VelocidadPx;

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
        double ax = coordenada.getX();
        double ay = coordenada.getY();
        double aOcupaEjeX = ax + tamano.getAncho();
        double aOcupaEjeY = ay + tamano.getLargo();

        double bx = otroActor.getCoordenada().getX();
        double by = otroActor.getCoordenada().getY();
        double bOcupaEjeX = ax + tamano.getAncho();
        double bOcupaEjeY = ay + tamano.getLargo();

        return ax < bOcupaEjeX && aOcupaEjeX > bx && ay < bOcupaEjeY && aOcupaEjeY > by;
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {return tamano;}


    protected abstract boolean bloqueadoPorAgua();
    protected abstract boolean bloqueadoPorAcero();
    protected abstract boolean bloqueadoPorLadrillo();

}
