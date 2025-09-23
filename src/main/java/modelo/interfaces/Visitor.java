package modelo.interfaces;

import modelo.entidades.*;

public interface Visitor {
    void visitarBloque(Bloque b);
    void visitarBase(Base b);
    void visitarSpawn(Spawn s);
    void visitarTanqueEnemigo(TanqueEnemigo te);
    void visitarTanqueJugador(TanqueJugador tj);
    void visitarBala(Bala b);
}
