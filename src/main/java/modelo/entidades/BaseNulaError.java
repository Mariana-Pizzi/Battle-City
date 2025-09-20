package modelo.entidades;

public class BaseNulaError extends RuntimeException {
    public BaseNulaError() {
        super("Base no puede ser nula");
    }
}
