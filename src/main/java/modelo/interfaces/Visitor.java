package modelo.interfaces;

import modelo.entidades.*;
import modelo.entidades.Bloques.Bloque;
import modelo.entidades.PowerUps.PowerUp;

public interface Visitor {
    void visitarBloque(Bloque b);
    void visitarBase(Base b);
    void visitarSpawn(Spawn s);
    void visitarTanqueEnemigo(TanqueBridge te);
    void visitarTanqueJugador(TanqueBridge tj);
    void visitarBala(Bala b);
    void visitarPowerUp(PowerUp p);
}
