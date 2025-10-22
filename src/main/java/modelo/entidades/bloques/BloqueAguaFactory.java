package modelo.entidades.bloques;

import modelo.entidades.impactoStrategy.ImpactoPasante;
import modelo.entidades.resistenciaStrategy.ResistenciaIndestructible;
import modelo.entidades.terrenoStrategy.TerrenoLiquido;
import modelo.interfaces.*;
import vistas.sprites.IdSprite;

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
    public IdSprite spriteId() {
        return IdSprite.WATER;
    }
}
