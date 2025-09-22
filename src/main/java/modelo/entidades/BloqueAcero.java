package modelo.entidades;

import modelo.excepciones.BalaNulaError;

public class BloqueAcero extends Bloque{
    public BloqueAcero(Coordenada coordenada) {
        super(coordenada, new TerrenoSolido());
    }

    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        return new ImpactoBloque(true, false);
    }
}
