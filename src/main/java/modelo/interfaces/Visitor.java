package modelo.interfaces;

import modelo.entidades.*;
import modelo.entidades.bloques.Bloque;

public interface Visitor {
    void visitarBloque(Bloque b);
    void visitarBase(Base b);
    void visitarTanqueEnemigo(TanqueBridge te);
    void visitarTanqueJugador(TanqueBridge tj);
    void visitarBala(Bala b);
}
