package modelo.entidades;

import modelo.excepciones.TanqueNuloError;
import modelo.interfaces.*;

public class TanqueBridge extends Actor implements Movible, Disparable, Destructible, Direccionable, Visitable, Colocable, Actualizable{
    public static final Tamano TAMANO = new Tamano(20, 20);

    private Direccion direccion;
    private int velocidadPx;
    private int fuerzaDisparo;
    private int vida;
    private boolean activo;
    private String spriteKey;
    private Coordenada coordenadaFutura;

    private Bala balaActiva;
    private Bala disparoPendiente;

    private final ControlTanque control;

    public TanqueBridge(Coordenada coord, int vida, int velocidadPx, int fuerzaDisparo, ControlTanque control, String spriteKey) {
        super(coord, TAMANO);
        this.vida = vida;
        this.control = control;
        this.direccion = Direccion.ARRIBA;
        this.velocidadPx = velocidadPx;
        this.fuerzaDisparo = fuerzaDisparo;
        this.activo = true;
        this.balaActiva = null;
        this.spriteKey = spriteKey;
    }

    public Direccion getDireccion() { return direccion; }
    public int getVelocidadPx() { return velocidadPx; }
    public int getFuerzaDisparo() { return fuerzaDisparo; }
    public Bala getBalaActiva() { return balaActiva; }
    public OrigenBala getOrigenBala() { return control.origenBala(); }

    void setBalaActivaYPendiente(Bala b) {
        this.balaActiva = b;
        this.disparoPendiente = b;
    }

    void mejorarDisparo(int fuerza) {
        this.fuerzaDisparo = fuerza;
    }

    public String getSpriteKey() {
        return spriteKey;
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

}
