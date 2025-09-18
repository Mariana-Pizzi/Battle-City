package modelo.entidades;

public class Jugador {

    private int id;
    private int vidas;
    private TanqueJugador tanque;

    public Jugador(int id) {
        this.id = id;
        this.vidas = 3;
    }

    public void asignarTanque(TanqueJugador tanque) {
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
