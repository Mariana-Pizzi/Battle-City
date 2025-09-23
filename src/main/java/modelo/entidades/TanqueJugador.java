package modelo.entidades;

import modelo.excepciones.DanoNegativoError;
import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.Posicionable;
import modelo.interfaces.Visitor;

public class TanqueJugador extends Tanque implements Posicionable {
    private long invulnerableHastaNanos;
    private long congeladoHastaNanos;

    public TanqueJugador(Coordenada coordenada) {
        super(coordenada, 3);
    }

    public boolean esInvulnerable() {
        return System.nanoTime() < invulnerableHastaNanos;
    }
    public boolean estaCongelado() {
        return System.nanoTime() < congeladoHastaNanos;
    }

    public void hacerInvulnerable(long ms, Reloj reloj) {
        invulnerableHastaNanos = Math.max(invulnerableHastaNanos, reloj.tiempoActualNanos() + ms * 1_000_000L);
    }
    public void congelar(long ms, Reloj reloj) {
        congeladoHastaNanos = Math.max(congeladoHastaNanos, reloj.tiempoActualNanos() + ms * 1_000_000L);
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
