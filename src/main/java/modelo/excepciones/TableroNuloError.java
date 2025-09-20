package modelo.excepciones;

public class TableroNuloError extends RuntimeException {
    public TableroNuloError() {
        super("El tablero no puede ser nulo");
    }
}
