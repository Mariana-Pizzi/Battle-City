package modelo.entidades;

import modelo.excepciones.ActorNuloError;
import modelo.excepciones.BalaNulaError;
import modelo.excepciones.DanoNegativoError;
import modelo.interfaces.Destructible;

public class BloqueLadrillo extends Bloque implements Destructible {
    private int resistencia;

    public BloqueLadrillo(Coordenada coordenada) {
        super(coordenada);
        this.resistencia = 3;
    }

    @Override
    public void recibirDano(int dano){
        if (dano < 0) {
            throw new DanoNegativoError();
        }
        resistencia -= dano;
        if(resistencia <= 0){
            marcarDestruido();
        }
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        if (actor == null) {
            throw new ActorNuloError();
        }
        return !estaDestruido() && actor.bloqueadoPorLadrillo();
    }


    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        recibirDano(bala.getDano());
        if (estaDestruido()) {
            return new ImpactoBloque(true, true);
        }
        return new ImpactoBloque(true, false);
    }
}
