package modelo.entidades;

public class VelocidadNegativaError extends RuntimeException {
    public VelocidadNegativaError() {
        super("Velocidad no puede ser negativa");
    }
}
