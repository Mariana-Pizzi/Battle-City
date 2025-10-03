package modelo.entidades.ImpactoStrategy;

import modelo.entidades.Bala;
import modelo.entidades.Bloques.Bloque;
import modelo.entidades.ImpactoBloque;
import modelo.interfaces.ImpactoStrategy;

public class ImpactoPasante implements ImpactoStrategy {
    @Override
    public ImpactoBloque resolverImpacto(Bloque bloque, Bala bala) {
        return new ImpactoBloque(false, false);
    }
}
