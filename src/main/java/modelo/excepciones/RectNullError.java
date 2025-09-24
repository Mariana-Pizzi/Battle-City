package modelo.excepciones;

public class RectNullError extends RuntimeException {
    public RectNullError() {
        super("El Rect no puede ser nulo");
    }
}
