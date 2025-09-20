package modelo.excepciones;

public class DanoNegativoError extends RuntimeException {
    public DanoNegativoError() {
        super("El daño no puede ser negativo");
    }
}
