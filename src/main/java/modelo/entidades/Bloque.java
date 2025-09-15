package modelo.entidades;

public abstract class Bloque extends Actor {
    public static final Tamano TAMANO = new Tamano(20,20);

    protected Bloque(Coordenada coordenada) {
        super(coordenada, TAMANO);
    }

    public abstract boolean bloqueaPasoDe(Actor actor);
}
