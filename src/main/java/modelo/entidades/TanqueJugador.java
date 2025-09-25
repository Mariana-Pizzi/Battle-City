package modelo.entidades;

import modelo.excepciones.DanoNegativoError;
import modelo.excepciones.NumeroInvalidoError;
import modelo.excepciones.RelojNuloError;
import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.Posicionable;
import modelo.interfaces.Visitor;

public class TanqueJugador extends Tanque implements Posicionable {
    private static final long CONGELACION_MS = 1500;

    private long invulnerableHastaNanos;
    private long congeladoHastaNanos;
    private boolean congeladoEnTick;

    public TanqueJugador(Coordenada coordenada) {
        super(coordenada, 3);
        this.congeladoEnTick = false;
    }

    public void prepararTick(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        this.congeladoEnTick = estaCongelado(reloj);
    }

    public void congelar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        long hasta = reloj.tiempoActualNanos() + CONGELACION_MS * 1_000_000L;
        if (hasta > congeladoHastaNanos) {
            congeladoHastaNanos = hasta;
        }
    }

    private boolean estaCongelado(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        return reloj.tiempoActualNanos() < congeladoHastaNanos;
    }

    @Override
    protected Bala crearBala() {
        return new Bala(getCoordenada(), direccion, fuerzaDisparo, OrigenBala.JUGADOR);
    }

    @Override
    public void mover() {
        if (!congeladoEnTick) {
            super.mover();
        }
    }

    @Override
    public void recibirDano(int dano){
        //si tiene proteccion no hiere
        if (dano < 0) {
            throw new DanoNegativoError();
        }
        vida -= dano;
        if (vida <= 0) {
            activo = false;
        }
    }

    @Override
    public void aceptar(Visitor visitor) {
        if (visitor == null){
            throw new VisitorNuloError();
        }
        visitor.visitarTanqueJugador(this);
    }
}
