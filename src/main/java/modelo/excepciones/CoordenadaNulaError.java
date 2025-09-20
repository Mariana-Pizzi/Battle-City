package modelo.excepciones;

public class CoordenadaNulaError extends RuntimeException {
    public CoordenadaNulaError() {
        super("La coordenada no puede ser nula");
    }
}
