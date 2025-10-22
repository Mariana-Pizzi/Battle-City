package controladores;

import modelo.entidades.TanqueBridge;
import modelo.entidades.YABC;


public class AccionDisparar extends AccionJugador {
    final private int jugador;

    public AccionDisparar(int jugador) {
        this.jugador = jugador;
    }

    @Override
    public void aplicar(YABC yabc){
        TanqueBridge tanque = jugadorActivo(yabc, jugador);
        if (tanque == null || !tanque.estaActivo()) {
            return;
        }
        tanque.disparar();
    }
}
