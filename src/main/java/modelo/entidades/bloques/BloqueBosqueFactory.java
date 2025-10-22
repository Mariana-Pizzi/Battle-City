package modelo.entidades.bloques;

import modelo.entidades.impactoStrategy.ImpactoPasante;
import modelo.entidades.resistenciaStrategy.ResistenciaIndestructible;
import modelo.entidades.terrenoStrategy.TerrenoCamuflaje;
import modelo.interfaces.BloqueFactory;
import modelo.interfaces.ImpactoStrategy;
import modelo.interfaces.ResistenciaStrategy;
import modelo.interfaces.TerrenoStrategy;
import vistas.sprites.IdSprite;

public class BloqueBosqueFactory implements BloqueFactory {
    @Override
    public TerrenoStrategy crearTerreno() {
        return new TerrenoCamuflaje();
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
    public IdSprite spriteId() {
        return IdSprite.FOREST;
    }
}
