package modelo.interfaces;

import modelo.entidades.Bloque;
import modelo.entidades.Coordenada;

public interface BloqueFactory {
    TerrenoStrategy crearTerreno();
    ResistenciaStrategy crearResistencia();
    ImpactoStrategy crearImpacto();
    String tipoSprite();
}
