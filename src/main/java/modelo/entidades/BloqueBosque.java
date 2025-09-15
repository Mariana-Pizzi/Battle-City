package modelo.entidades;

public class BloqueBosque extends Bloque{
    public BloqueBosque(Coordenada coordenada) {
        super(coordenada);
    }

    public boolean bloqueaPasoDe(Actor actor){
        return false;
    }
}
