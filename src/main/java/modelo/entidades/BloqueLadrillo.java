package modelo.entidades;

public class BloqueLadrillo extends Bloque implements Destructible {
    private int resistencia;
    private boolean destruido;

    public BloqueLadrillo(Coordenada coordenada) {
        super(coordenada);
        this.resistencia = 3;
        this.destruido = false;
    }

    @Override
    public void recibirDano(int dano){
        resistencia -= dano;
        if(resistencia <= 0){
            destruido = true;
        }
    }

    @Override
    public boolean bloqueaPasoDe(Actor actor){
        return !destruido && actor.bloqueadoPorLadrillo();
    }


    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        recibirDano(bala.getDano());
        if (destruido) {
            return new ImpactoBloque(true, true);
        }
        return new ImpactoBloque(true, false);
    }
}
