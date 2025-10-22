package controladores;

import modelo.entidades.*;

public class AccionMover extends AccionJugador {
    final private int jugador;
    final private Direccion direccion;

    public AccionMover(int jugador, Direccion direccion) {
        this.jugador = jugador;
        this.direccion = direccion;
    }

    @Override
    public void aplicar(YABC yabc) {
        TanqueBridge tanque = jugadorActivo(yabc, jugador);
        if (tanque == null || !tanque.estaActivo()) {
            return;
        }
        tanque.cambiarDireccion(direccion);
        tanque.mover();
    }
}
