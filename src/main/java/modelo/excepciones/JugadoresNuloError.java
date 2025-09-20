package modelo.excepciones;

public class JugadoresNuloError extends RuntimeException {
    public JugadoresNuloError() {
        super("Jugadores nulo");
    }
}
