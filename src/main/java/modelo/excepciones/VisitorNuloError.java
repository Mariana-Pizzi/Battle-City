package modelo.excepciones;

public class VisitorNuloError extends RuntimeException {
    public VisitorNuloError() {
        super("Visitor no puede ser nulo");
    }
}
