package modelo.entidades;

import modelo.excepciones.ActorNuloError;
import modelo.excepciones.BalaNulaError;

public class BloqueBosque extends Bloque{
    public BloqueBosque(Coordenada coordenada) {
        super(coordenada);
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        if (actor == null) {
            throw new ActorNuloError();
        }
        return false;
    }

    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        return new ImpactoBloque(false, false);
    }
}
