package modelo.entidades;

public class Jugador {

    public Jugador(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id del jugador no puede ser negativo");
        }
    }
}
