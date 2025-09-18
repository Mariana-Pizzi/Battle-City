package modelo.entidades;

public class BloqueAgua extends Bloque{
    public BloqueAgua(Coordenada coordenada) {
        super(coordenada);
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        return actor.bloqueadoPorAgua();
    }

    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        return new ImpactoBloque(false, false);
    }


}
