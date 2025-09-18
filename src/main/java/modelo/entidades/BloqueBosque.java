package modelo.entidades;

public class BloqueBosque extends Bloque{
    public BloqueBosque(Coordenada coordenada) {
        super(coordenada);
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        return false;
    }

    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        return new ImpactoBloque(false, false);
    }
}
