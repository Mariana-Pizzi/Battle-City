package modelo.entidades;

public class DireccionNulaError extends RuntimeException {
    public DireccionNulaError() {
        super("Direccion Nula");
    }
}
