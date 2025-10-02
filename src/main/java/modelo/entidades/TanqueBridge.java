package modelo.entidades;

import modelo.excepciones.TanqueNuloError;
import modelo.interfaces.*;
import vistas.sprites.AspectoTanque;

public class TanqueBridge implements Movible, Disparable, Destructible, Direccionable, Visitable, Colocable, Actualizable, Posicionable, Delimitable, Transitable{
    public static final Tamano TAMANO = new Tamano(20, 20);

    private Coordenada coordenada;
    private Direccion direccion;
    private int velocidadPx;
    private int fuerzaDisparo;
    private int vida;
    private boolean activo;
    private AspectoTanque aspecto;
    private RegistroEventos eventos;
    private final EventoSonido eventoImpactoNoLetal;
    private Coordenada coordenadaFutura;

    private Bala balaActiva;
    private Bala disparoPendiente;

    private final ControlTanque control;

    public TanqueBridge(Coordenada coord, int vida, int velocidadPx, int fuerzaDisparo, ControlTanque control, AspectoTanque aspecto) {
        this(coord, vida, velocidadPx, fuerzaDisparo, control, aspecto, null);
    }

    public TanqueBridge(Coordenada coord, int vida, int velocidadPx, int fuerzaDisparo, ControlTanque control, AspectoTanque aspecto, EventoSonido eventoImpactoNoLetal) {
        this.coordenada = coord;
        this.vida = vida;
        this.control = control;
        this.direccion = Direccion.ARRIBA;
        this.velocidadPx = velocidadPx;
        this.fuerzaDisparo = fuerzaDisparo;
        this.activo = true;
        this.balaActiva = null;
        this.aspecto = aspecto;
        this.eventoImpactoNoLetal = eventoImpactoNoLetal;
    }

    public Direccion getDireccion() { return direccion; }
    public int getVelocidadPx() { return velocidadPx; }
    public int getFuerzaDisparo() { return fuerzaDisparo; }
    public OrigenBala getOrigenBala() { return control.origenBala(); }

    void setBalaActivaYPendiente(Bala b) {
        this.balaActiva = b;
        this.disparoPendiente = b;
    }

    void mejorarDisparo(int fuerza) {
        this.fuerzaDisparo = fuerza;
    }

    public AspectoTanque getAspecto() {
        return aspecto;
    }

    public void definirAspecto(AspectoTanque nuevoAspecto) {
        if (nuevoAspecto == null) {
            throw new TanqueNuloError();
        }
        this.aspecto = nuevoAspecto;
    }

    public void setRegistroEventos(RegistroEventos eventos) {
        this.eventos = eventos;
    }

    public void solicitarMovimiento(Coordenada coordenadaFutura) {
        if (!estaActivo()) return;
        this.coordenadaFutura = coordenadaFutura;
    }

    public void solicitarMovimiento() {
        solicitarMovimiento(direccion.comoVectorUnitario());
    }

    public Coordenada consumirMovimientoPendiente() {
        Coordenada c = coordenadaFutura;
        coordenadaFutura = null;
        return c;
    }

    @Override
    public void cambiarDireccion(Direccion d) {
        if (!activo) throw new TanqueNuloError();
        this.direccion = d;
    }

    @Override
    public void mover() {
        control.mover(this);
    }

    @Override
    public boolean puedeDisparar() {
        if (balaActiva == null) return true;
        return !balaActiva.estaActivo();
    }

    @Override
    public Bala disparar() {
        return control.intentarDisparar(this);
    }

    @Override
    public Bala consumirDisparoPendiente() {
        if (disparoPendiente == null) return null;
        Bala b = disparoPendiente;
        disparoPendiente = null;
        return b;
    }

    @Override
    public void recibirDano(int dano) {
        control.recibirDano(this, dano);
    }

    void quitarVida(int dano) {
        vida -= dano;
        if (vida <= 0) activo = false;
    }

    public boolean estaActivo() { return activo; }

    public void hacerInvulnerable(long ms, Reloj r) {
        control.hacerInvulnerable(ms, r);
    }

    public void recibirImpacto(Bala bala, Reloj r){
        if(bala.esMismoEquipo(this)){
            control.congelar(r);
        } else {
            bala.herir(this);
            if (eventos == null) {
                return;
            }
            if (!activo) {
                eventos.registrar(EventoSonido.TANQUE_DESTRUIDO);
            } else if (eventoImpactoNoLetal != null) {
                eventos.registrar(eventoImpactoNoLetal);
            }
        }
        bala.destruir();
    }

    @Override
    public void aceptar(Visitor v) {
        if (control.origenBala() == OrigenBala.JUGADOR){
            v.visitarTanqueJugador(this);
        } else {
            v.visitarTanqueEnemigo(this);
        }
    }

    @Override
    public boolean permitePasoCon(TerrenoStrategy t) {
        return t.permitePasoDe(this);
    }

    @Override
    public void colocarEn(Tablero tablero) {
        aceptar(tablero);
    }

    @Override
    public void actualizar(Reloj r) {
        control.prepararTick(r);
        control.actualizarIA(this, r);
    }

    public int getVida() {
        return vida;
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
