package modelo.entidades;

import modelo.excepciones.ActorNuloError;
import modelo.excepciones.BalaNulaError;

public class BloqueAcero extends Bloque{
    public BloqueAcero(Coordenada coordenada) {
        super(coordenada);
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        if (actor == null) {
            throw new ActorNuloError();
        }
        return actor.bloqueadoPorAcero();
    }

    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        return new ImpactoBloque(true, false);
    }
}
