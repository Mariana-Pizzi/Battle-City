package modelo.excepciones;

public class CeldaOcupadaError extends RuntimeException {
    public CeldaOcupadaError(String message) {
        super(message);
    }
}
