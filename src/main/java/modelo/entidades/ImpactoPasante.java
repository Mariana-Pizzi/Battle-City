package modelo.entidades;

import modelo.interfaces.ImpactoStrategy;

public class ImpactoPasante implements ImpactoStrategy {
    @Override
    public ImpactoBloque resolverImpacto(Bloque bloque, Bala bala) {
        return new ImpactoBloque(false, false);
    }
}
