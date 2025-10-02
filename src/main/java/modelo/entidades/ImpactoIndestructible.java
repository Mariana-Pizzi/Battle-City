package modelo.entidades;

import modelo.interfaces.ImpactoStrategy;

public class ImpactoIndestructible implements ImpactoStrategy {
    @Override
    public ImpactoBloque resolverImpacto(Bloque bloque, Bala bala) {
        return new ImpactoBloque(true, false, EventoSonido.IMPACTO_BLOQUE_ACERO);
    }
}
