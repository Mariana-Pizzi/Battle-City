package modelo.excepciones;

public class TanqueNuloError extends RuntimeException {
    public TanqueNuloError() {
        super("El tanque no puede ser nulo");
    }
}
