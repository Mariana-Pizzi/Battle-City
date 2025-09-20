package modelo.entidades;

public class TableroNuloError extends RuntimeException {
    public TableroNuloError() {
        super("El tablero no puede ser nulo");
    }
}
