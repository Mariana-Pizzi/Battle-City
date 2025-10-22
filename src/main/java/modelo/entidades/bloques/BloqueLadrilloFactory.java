package modelo.entidades.bloques;

import modelo.entidades.impactoStrategy.ImpactoConResistencia;
import modelo.entidades.resistenciaStrategy.ResistenciaConVida;
import modelo.entidades.terrenoStrategy.TerrenoSolido;
import modelo.interfaces.BloqueFactory;
import modelo.interfaces.ImpactoStrategy;
import modelo.interfaces.ResistenciaStrategy;
import modelo.interfaces.TerrenoStrategy;
import vistas.sprites.IdSprite;

public class BloqueLadrilloFactory implements BloqueFactory {
    @Override
    public TerrenoStrategy crearTerreno() {
        return new TerrenoSolido();
    }

    @Override
    public ResistenciaStrategy crearResistencia() {
        return new ResistenciaConVida(3);
    }

    @Override
    public ImpactoStrategy crearImpacto() {
        return new ImpactoConResistencia();
    }

    @Override
    public IdSprite spriteId() {
        return IdSprite.BRICK;
    }
}
