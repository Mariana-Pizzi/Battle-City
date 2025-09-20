package modelo.entidades;

import modelo.excepciones.ActorNuloError;
import modelo.excepciones.BalaNulaError;

public class BloqueAgua extends Bloque{
    public BloqueAgua(Coordenada coordenada) {
        super(coordenada);
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        if (actor == null) {
            throw new ActorNuloError();
        }
        return actor.bloqueadoPorAgua();
    }

    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        return new ImpactoBloque(false, false);
    }


}
