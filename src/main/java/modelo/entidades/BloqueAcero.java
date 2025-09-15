package modelo.entidades;

public class BloqueAcero extends Bloque{
    public BloqueAcero(Coordenada coordenada) {
        super(coordenada);
    }

    public boolean bloqueaPasoDe(Actor actor){
        return actor.bloqueadoPorAcero();
    }
}
