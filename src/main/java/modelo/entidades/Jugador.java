package modelo.entidades;

import modelo.excepciones.TanqueNuloError;

public class Jugador {

    private TanqueJugador tanque;

    public Jugador(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id del jugador no puede ser negativo");
        }
    }

    public void asignarTanque(TanqueJugador tanque) {
        if (tanque == null) {
            throw new TanqueNuloError();
        }
        this.tanque = tanque;
    }
}
