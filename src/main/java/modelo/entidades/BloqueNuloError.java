package modelo.entidades;

public class BloqueNuloError extends RuntimeException {
    public BloqueNuloError() {
        super("Bloque no puede ser nulo");
    }
}
