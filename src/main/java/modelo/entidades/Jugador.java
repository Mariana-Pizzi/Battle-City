package modelo.entidades;

import modelo.excepciones.TanqueNuloError;

public class Jugador {

    private TanqueBridge tanque;

    public Jugador(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id del jugador no puede ser negativo");
        }
    }

    public void asignarTanque(TanqueBridge tanque) {
        if (tanque == null) {
            throw new TanqueNuloError();
        }
        this.tanque = tanque;
    }
}
