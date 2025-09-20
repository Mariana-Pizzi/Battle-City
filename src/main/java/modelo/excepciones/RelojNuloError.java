package modelo.excepciones;

public class RelojNuloError extends RuntimeException {
    public RelojNuloError() {
        super("El reloj no puede ser nulo");
    }
}
