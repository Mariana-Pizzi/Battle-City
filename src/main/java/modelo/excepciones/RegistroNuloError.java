package modelo.excepciones;

public class RegistroNuloError extends RuntimeException {
    public RegistroNuloError() {
        super("Registro no puede ser nulo");
    }
}
