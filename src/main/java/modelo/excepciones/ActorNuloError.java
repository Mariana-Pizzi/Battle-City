package modelo.excepciones;

public class ActorNuloError extends RuntimeException {
    public ActorNuloError() {
        super("El actor no puede ser nulo");
    }
}
