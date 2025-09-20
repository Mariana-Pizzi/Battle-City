package modelo.excepciones;

public class TamanoNuloError extends RuntimeException {
    public TamanoNuloError() {
        super("El tamaño no puede ser nulo");
    }
}
