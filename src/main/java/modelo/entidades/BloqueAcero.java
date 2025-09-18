package modelo.entidades;

public class BloqueAcero extends Bloque{
    public BloqueAcero(Coordenada coordenada) {
        super(coordenada);
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        return actor.bloqueadoPorAcero();
    }

    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        return ImpactoBloque.soloDestruirBala();
    }
}
