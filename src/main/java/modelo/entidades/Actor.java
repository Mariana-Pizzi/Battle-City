package modelo.entidades;

public abstract class Actor {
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

    protected Coordenada getCoordenada() {
        return coordenada;
    }

    protected boolean getActivo() {
        return activo;
    }

}
