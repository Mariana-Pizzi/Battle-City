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
    private boolean invulnerableEnTick;
    private long congeladoHastaNanos;
    private boolean congeladoEnTick;

    public TanqueJugador(Coordenada coordenada) {
        super(coordenada, 3);
        this.congeladoEnTick = false;
        this.congeladoHastaNanos = 0;
        this.invulnerableEnTick = false;
        this.invulnerableHastaNanos = 0;
    }

    public void prepararTick(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        long ahora = reloj.tiempoActualNanos();
        this.congeladoEnTick = estaCongelado(reloj);
        this.invulnerableEnTick = estaInvulnerable(reloj);
    }

    public boolean estaCongelado(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        return reloj.tiempoActualNanos() < congeladoHastaNanos;
    }

    public boolean estaInvulnerable(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        return reloj.tiempoActualNanos() < invulnerableHastaNanos;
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

    public void hacerInvulnerable(long ms, Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        long hasta = reloj.tiempoActualNanos() + ms * 1_000_000L;
        if (hasta > invulnerableHastaNanos) {
            invulnerableHastaNanos = hasta;
        }
    }

    public void mejorarDisparo(int mejoraFuerza) {
        this.fuerzaDisparo = mejoraFuerza;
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
        if (dano < 0) {
            throw new DanoNegativoError();
        }
        if(!invulnerableEnTick){
            vida -= dano;
            if (vida <= 0) {
                activo = false;
            }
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
