package modelo.entidades;

public class ArchivoNoEncontradoError extends RuntimeException {
    public ArchivoNoEncontradoError(String message) {
        super(message);
    }
}
