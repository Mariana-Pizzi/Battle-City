package modelo.excepciones;

public class BalaNulaError extends RuntimeException {
    public BalaNulaError() {
        super("Bala no puede ser nula");
    }
}
