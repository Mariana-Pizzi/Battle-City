package modelo.entidades;

import modelo.excepciones.*;
import modelo.interfaces.*;

public class Bala implements Movible, Actualizable, Colocable, Posicionable, Delimitable, Visitable, Transitable {
    public static final Tamano TAMANO = new Tamano(6, 6);

    private Coordenada coordenada;
    private Direccion direccion;
    private int dano;
    private int velocidadPx;
    private boolean activo;
    private OrigenBala origen;

    public Bala(Coordenada coordenada, Direccion direccion, int dano, OrigenBala origen) {
        this.coordenada = coordenada;
        this.direccion = direccion;
        this.dano = dano;
        this.velocidadPx = 250;
        this.activo = true;
        this.origen = origen;
    }

    public boolean esMismoEquipo(TanqueBridge tanque) {
        return tanque.getOrigenBala() == origen;
    }

    public void herir(Destructible destructible) {
       destructible.recibirDano(dano);
    }

    public void destruir() {
        this.activo = false;
    }

    public boolean estaActivo() {
        return activo;
    }

    public void mover(double dt) {
        if (dt < 0) throw new NumeroInvalidoError("El tiempo no puede ser negativo");
        double velocidad = velocidadPx * dt;
        direccion.mover(getCoordenada(), velocidad);
    }

    @Override
    public void mover() {
        mover(1.0);
    }

    @Override
    public void actualizar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        double dt = reloj.milisDesdeUltimoAvance() / 1000;
        mover(dt);
    }

    @Override
    public boolean permitePasoCon(TerrenoStrategy terreno) {
        return terreno.permitePasoDe(this);
    }

    @Override
    public void aceptar(Visitor visitor) {
        if (visitor == null){
            throw new VisitorNuloError();
        }
        visitor.visitarBala(this);
    }

    @Override
    public void colocarEn(Tablero tablero) {
        aceptar(tablero);
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {return TAMANO;}

    @Override
    public Rect delimitar() {
        return new Rect(coordenada, TAMANO);
    }
}
