package modelo.excepciones;

public class NumeroInvalidoError extends RuntimeException {
    public NumeroInvalidoError(String message) {
        super(message);
    }
}
