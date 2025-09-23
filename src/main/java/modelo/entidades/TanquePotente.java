package modelo.entidades;

public class TanquePotente extends TanqueEnemigo{
    public TanquePotente(Coordenada coordenada) {
        super(coordenada, 1, new IAEstadoSimple());
        setCooldownDisparoMs(1000);
    }
}
