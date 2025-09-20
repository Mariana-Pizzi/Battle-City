package modelo.excepciones;

public class ValidacionXMLException extends RuntimeException {
    public ValidacionXMLException(String message) {
        super(message);
    }

    public ValidacionXMLException(String message, Throwable cause) {
        super(message, cause);
    }
}
