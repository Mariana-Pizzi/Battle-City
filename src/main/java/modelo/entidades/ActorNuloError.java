package modelo.entidades;

public class ActorNuloError extends RuntimeException {
    public ActorNuloError() {
        super("El actor no puede ser nulo");
    }
}
