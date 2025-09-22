package modelo.entidades;

public class RectNullError extends RuntimeException {
    public RectNullError() {
        super("El Rect no puede ser nulo");
    }
}
