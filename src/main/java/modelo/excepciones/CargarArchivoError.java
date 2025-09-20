package modelo.excepciones;

public class CargarArchivoError extends RuntimeException {
    public CargarArchivoError(String message) {
        super(message);
    }

    public CargarArchivoError(String message, Throwable cause) {
        super(message, cause);
    }
}
