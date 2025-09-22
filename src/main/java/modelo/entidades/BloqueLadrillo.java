package modelo.entidades;

import modelo.excepciones.BalaNulaError;
import modelo.excepciones.DanoNegativoError;
import modelo.interfaces.Destructible;

public class BloqueLadrillo extends Bloque implements Destructible {
    private int resistencia;

    public BloqueLadrillo(Coordenada coordenada) {
        super(coordenada, new TerrenoSolido());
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
