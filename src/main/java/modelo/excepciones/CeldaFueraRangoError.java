package modelo.excepciones;

public class CeldaFueraRangoError extends RuntimeException {
    public CeldaFueraRangoError(String message) {
        super(message);
    }
}
