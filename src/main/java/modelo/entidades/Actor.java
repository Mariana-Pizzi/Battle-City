package modelo.entidades;

public abstract class Actor implements Entidad {
    private boolean activo;
    private Tamano tamano;
    private Coordenada coordenada;

    protected Actor(Coordenada coordenada, Tamano tamano) {
        this.coordenada = coordenada;
        this.tamano = tamano;
        activo = true;
    }

    protected boolean colicionaCon(Actor otroActor){
        return coordenada.estaEnMismoLugar(otroActor.coordenada);
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {return tamano;}

    protected boolean getActivo() {
        return activo;
    }

    protected abstract boolean bloqueadoPorAgua();

    protected abstract boolean bloqueadoPorAcero();

    protected abstract boolean bloqueadoPorLadrillo();

}
