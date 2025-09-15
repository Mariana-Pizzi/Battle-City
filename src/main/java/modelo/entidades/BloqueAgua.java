package modelo.entidades;

public class BloqueAgua extends Bloque{
    public BloqueAgua(Coordenada coordenada) {
        super(coordenada);
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        return actor.bloqueadoPorAgua();
    }


}
