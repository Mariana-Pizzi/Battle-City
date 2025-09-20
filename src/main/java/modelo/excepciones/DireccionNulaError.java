package modelo.excepciones;

public class DireccionNulaError extends RuntimeException {
    public DireccionNulaError() {
        super("Direccion Nula");
    }
}
