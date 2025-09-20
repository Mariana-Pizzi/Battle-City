package modelo.entidades;

import modelo.interfaces.Destructible;

public class BloqueLadrillo extends Bloque implements Destructible {
    private int resistencia;

    public BloqueLadrillo(Coordenada coordenada) {
        super(coordenada);
        this.resistencia = 3;
    }

    @Override
    public void recibirDano(int dano){
        resistencia -= dano;
        if(resistencia <= 0){
            marcarDestruido();
        }
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        return !estaDestruido() && actor.bloqueadoPorLadrillo();
    }


    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        recibirDano(bala.getDano());
        if (estaDestruido()) {
            return new ImpactoBloque(true, true);
        }
        return new ImpactoBloque(true, false);
    }
}
