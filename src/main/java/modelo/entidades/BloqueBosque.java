package modelo.entidades;

import modelo.excepciones.BalaNulaError;

public class BloqueBosque extends Bloque{
    public BloqueBosque(Coordenada coordenada) {
        super(coordenada, new TerrenoCamuflaje());
    }

    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        return new ImpactoBloque(false, false);
    }
}
