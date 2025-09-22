package modelo.entidades;

import modelo.interfaces.Entidad;
import modelo.interfaces.RegistroTablero;

public abstract class Bloque implements Entidad {
    public static final Tamano TAMANO = new Tamano(20,20);

    private Coordenada coordenada;
    private Tamano tamano;
    private boolean destruido;

    protected Bloque(Coordenada coordenada) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.destruido = false;
    }

    public abstract boolean bloqueaPasoDe(Actor actor);

    public abstract ImpactoBloque reaccionarAlImpacto(Bala bala);

    public void marcarDestruido() {
        destruido = true;
    }

    public boolean estaDestruido() {
        return destruido;
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {
        return tamano;
    }

    @Override
    public Rect hitbox(){
        return new Rect(coordenada, tamano);
    }

    @Override
    public void aceptar(RegistroTablero registro) {
        registro.registrar(this);
    }
}
