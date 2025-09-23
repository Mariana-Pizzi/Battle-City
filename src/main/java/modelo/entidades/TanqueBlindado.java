package modelo.entidades;

public class TanqueBlindado extends TanqueEnemigo {
    public TanqueBlindado(Coordenada coordenada) {
        super(coordenada, 3, new IAEstadoSimple());
    }
}
