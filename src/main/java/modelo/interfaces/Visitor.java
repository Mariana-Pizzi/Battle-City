package modelo.interfaces;

import modelo.entidades.*;

public interface Visitor {
    void visitarBloque(Bloque b);
    void visitarBase(Base b);
    void visitarSpawn(Spawn s);
    void visitarTanqueEnemigo(TanqueBridge te);
    void visitarTanqueJugador(TanqueBridge tj);
    void visitarBala(Bala b);
    void visitarPowerUp(PowerUp p);
}
