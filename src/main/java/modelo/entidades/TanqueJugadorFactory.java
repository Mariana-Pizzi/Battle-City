package modelo.entidades;

import modelo.interfaces.TanqueFactory;

public class TanqueJugadorFactory implements TanqueFactory {
    private static final long CONGELACION_MS = 1500;
    private static final long COOLDOWN_MS = 0;
    private static final int VIDA = 3;
    private static final int VELOCIDAD = 2;
    private static final int FUERZA_DISPARO = 1;

    @Override
    public TanqueBridge crear(Coordenada coordenada) {
        ControlJugador control = new ControlJugador( new Movimiento(), new Disparo(COOLDOWN_MS), new DefensaJugador());
        return new TanqueBridge(coordenada, VIDA, VELOCIDAD, FUERZA_DISPARO, control);
    }
    /*
    public TanqueJugadorFactory(Coordenada coordenada) {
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

     */
}
