package modelo.interfaces;

public interface BloqueFactory {
    TerrenoStrategy crearTerreno();
    ResistenciaStrategy crearResistencia();
    ImpactoStrategy crearImpacto();
    String tipoSprite();
}
