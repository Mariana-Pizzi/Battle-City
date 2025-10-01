package modelo.entidades;

import modelo.interfaces.*;

public class BloqueAguaFactory implements BloqueFactory {
    @Override
    public TerrenoStrategy crearTerreno() {
        return new TerrenoLiquido();
    }
    @Override
    public ResistenciaStrategy crearResistencia() {
        return new ResistenciaIndestructible();
    }
    @Override
    public ImpactoStrategy crearImpacto() {
        return new ImpactoPasante();
    }
    @Override
    public String tipoSprite() {
        return "waterBlock";
    }
}
