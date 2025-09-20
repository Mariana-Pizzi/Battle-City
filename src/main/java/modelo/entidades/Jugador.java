package modelo.entidades;

import modelo.excepciones.TanqueNuloError;

public class Jugador {

    private int id;
    private int vidas;
    private TanqueJugador tanque;

    public Jugador(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id del jugador no puede ser negativo");
        }
        this.id = id;
        this.vidas = 3;
    }

    public void asignarTanque(TanqueJugador tanque) {
        if (tanque == null) {
            throw new TanqueNuloError();
        }
        this.tanque = tanque;
    }

    public void perderVida() {
        this.vidas--;
    }

    public boolean estaVivo() {
        return vidas > 0;
    }

    public int getId() {
        return id;
    }
}
