package modelo.entidades;

public enum ModoJuego {
    UN_JUGADOR(1),
    DOS_JUGADORES(2);

    private int valor;

    ModoJuego(int valor) {
        this.valor = valor;
    }

    public int getCantJugadores() {
        return valor;
    }
}
