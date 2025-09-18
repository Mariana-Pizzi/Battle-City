package modelo.entidades;

public abstract class Bloque implements Entidad {
    public static final Tamano TAMANO = new Tamano(20,20);

    private Coordenada coordenada;
    private Tamano tamano;

    protected Bloque(Coordenada coordenada) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
    }

    public abstract boolean bloqueaPasoDe(Actor actor);

    public abstract ImpactoBloque reaccionarAlImpacto(Bala bala);

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {
        return tamano;
    }

    @Override
    public void aceptar(RegistroTablero registro) {
        registro.registrar(this);
    }
}
