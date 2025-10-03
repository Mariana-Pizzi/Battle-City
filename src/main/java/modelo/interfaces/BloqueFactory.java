package modelo.interfaces;

import vistas.sprites.IdSprite;

public interface BloqueFactory {
    TerrenoStrategy crearTerreno();
    ResistenciaStrategy crearResistencia();
    ImpactoStrategy crearImpacto();
    IdSprite spriteId();
}
