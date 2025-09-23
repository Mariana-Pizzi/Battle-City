package modelo.entidades;

public class TanqueBasico extends TanqueEnemigo{
    public TanqueBasico(Coordenada coordenada) {
        super(coordenada, 1, new IAEstadoSimple());
    }
}
