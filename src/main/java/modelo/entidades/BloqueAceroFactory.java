package modelo.entidades;

import modelo.interfaces.BloqueFactory;
import modelo.interfaces.ImpactoStrategy;
import modelo.interfaces.ResistenciaStrategy;
import modelo.interfaces.TerrenoStrategy;

public class BloqueAceroFactory implements BloqueFactory {
    @Override
    public TerrenoStrategy crearTerreno() {
        return new TerrenoSolido();
    }
    @Override
    public ResistenciaStrategy crearResistencia() {
        return new ResistenciaIndestructible();
    }
    @Override
    public ImpactoStrategy crearImpacto() {
        return new ImpactoIndestructible();
    }
    @Override
    public String tipoSprite() {
        return "steelBlock";
    }
}
