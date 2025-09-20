package modelo.interfaces;

import modelo.entidades.*;

public interface RegistroTablero {
    void registrar(Bloque b);
    void registrar(Base b);
    void registrar(Spawn s);
    void registrar(TanqueEnemigo te);
    void registrar(TanqueJugador tj);
    void registrar(Bala b);
}
