package modelo.entidades;

public class TanqueRapido extends TanqueEnemigo{
    public TanqueRapido(Coordenada coordenada) {
        super(coordenada, 1, new IAEstadoSimple());
        setVelocidadPxPorFrame(4);
    }
}
