package modelo.entidades;

public class TanqueJugador extends Tanque implements Entidad {
    private long invulnerableHastaNanos;
    private long congeladoHastaNanos;

    public TanqueJugador(Coordenada coordenada, int vida) {
        super(coordenada, vida);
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
        vida -= dano;
        if (vida <= 0) {
            activo = false;
        }
    }

    @Override
    public void aceptar(RegistroTablero registro) {
        registro.registrar(this);
    }
}
