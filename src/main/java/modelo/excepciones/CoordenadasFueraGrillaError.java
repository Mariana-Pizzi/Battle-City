package modelo.excepciones;

public class CoordenadasFueraGrillaError extends RuntimeException {
    public CoordenadasFueraGrillaError(String message) {
        super(message);
    }
}
