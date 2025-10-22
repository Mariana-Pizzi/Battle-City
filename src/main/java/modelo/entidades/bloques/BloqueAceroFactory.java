package modelo.entidades.bloques;

import modelo.entidades.impactoStrategy.ImpactoIndestructible;
import modelo.entidades.resistenciaStrategy.ResistenciaIndestructible;
import modelo.entidades.terrenoStrategy.TerrenoSolido;
import modelo.interfaces.BloqueFactory;
import modelo.interfaces.ImpactoStrategy;
import modelo.interfaces.ResistenciaStrategy;
import modelo.interfaces.TerrenoStrategy;
import vistas.sprites.IdSprite;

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
    public IdSprite spriteId() {
        return IdSprite.STEEL;
    }
}
