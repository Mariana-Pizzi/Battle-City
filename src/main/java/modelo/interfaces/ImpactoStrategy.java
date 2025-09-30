package modelo.interfaces;

import modelo.entidades.Bala;
import modelo.entidades.Bloque;
import modelo.entidades.ImpactoBloque;

public interface ImpactoStrategy {
    ImpactoBloque resolverImpacto(Bloque bloque, Bala bala);
}
