package modelo.entidades.ImpactoStrategy;

import modelo.entidades.Bala;
import modelo.entidades.Bloques.Bloque;
import modelo.entidades.EventoSonido;
import modelo.entidades.ImpactoBloque;
import modelo.interfaces.ImpactoStrategy;

public class ImpactoConResistencia implements ImpactoStrategy {
    @Override
    public ImpactoBloque resolverImpacto(Bloque bloque, Bala bala) {
        bala.herir(bloque);
        if (bloque.estaDestruido()) {
            return new ImpactoBloque(true, true, EventoSonido.BLOQUE_LADRILLO_DESTRUIDO);
        }
        return new ImpactoBloque(true, false);
    }
}
