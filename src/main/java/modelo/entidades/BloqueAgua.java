package modelo.entidades;

import modelo.excepciones.BalaNulaError;

public class BloqueAgua extends Bloque{
    public BloqueAgua(Coordenada coordenada) {
        super(coordenada, new TerrenoLiquido());
    }

    @Override
    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        return new ImpactoBloque(false, false);
    }


}
