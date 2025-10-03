package modelo.entidades.ImpactoStrategy;

import modelo.entidades.Bala;
import modelo.entidades.Bloques.Bloque;
import modelo.entidades.EventoSonido;
import modelo.entidades.ImpactoBloque;
import modelo.interfaces.ImpactoStrategy;

public class ImpactoIndestructible implements ImpactoStrategy {
    @Override
    public ImpactoBloque resolverImpacto(Bloque bloque, Bala bala) {
        return new ImpactoBloque(true, false, EventoSonido.IMPACTO_BLOQUE_ACERO);
    }
}
