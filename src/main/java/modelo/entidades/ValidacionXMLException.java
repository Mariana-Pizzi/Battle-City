package modelo.entidades;

import org.xml.sax.SAXParseException;

public class ValidacionXMLException extends RuntimeException {
    public ValidacionXMLException(String message) {
        super(message);
    }

    public ValidacionXMLException(String message, Throwable cause) {
        super(message, cause);
    }
}
