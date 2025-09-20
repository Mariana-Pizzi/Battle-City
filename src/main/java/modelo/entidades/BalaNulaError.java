package modelo.entidades;

public class BalaNulaError extends RuntimeException {
    public BalaNulaError() {
        super("Bala no puede ser nula");
    }
}
