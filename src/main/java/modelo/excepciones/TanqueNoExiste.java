package modelo.excepciones;

public class TanqueNoExiste extends RuntimeException {
    public TanqueNoExiste(String message) {
        super(message);
    }
}
