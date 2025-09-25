package modelo.entidades;

import modelo.excepciones.DanoNegativoError;
import modelo.excepciones.DireccionNulaError;
import modelo.excepciones.TanqueNoExiste;
import modelo.interfaces.*;

public abstract class Tanque extends Actor implements Movible, Disparable, Destructible, Direccionable, Visitable, Colocable {
    public static final Tamano TAMANO = new Tamano(20,20);

    protected Direccion direccion;
    protected int velocidadPx;
    protected int vida;
    protected Bala balaActiva;
    protected Bala disparoPendiente;
    protected boolean activo;
    protected int fuerzaDisparo;

    public Tanque(Coordenada coordenada, int vida) {
        super(coordenada, TAMANO);
        this.vida = vida;
        this.activo = true;
        this.direccion = Direccion.ARRIBA;
        this.velocidadPx = 2;
        this.fuerzaDisparo = 1;
    }

    protected abstract Bala crearBala();

    @Override
    public void cambiarDireccion(Direccion direccion) {
        if (direccion == null) {
            throw new DireccionNulaError();
        }
        if(!activo){
            throw new TanqueNoExiste("Tanque muerto");
        }
        this.direccion = direccion;
    }

    @Override
    public void mover() {
        direccion.mover(getCoordenada(), velocidadPx);
    }

    @Override
    public boolean puedeDisparar() {
        return balaActiva == null || !balaActiva.estaActivo();
    }

    @Override
    public Bala disparar() {
        if (!puedeDisparar()) {
            return null;
        }
        Bala nueva = crearBala();
        this.balaActiva = nueva;
        this.disparoPendiente = nueva;
        return nueva;
    }

    @Override
    public Bala consumirDisparoPendiente() {
        if (disparoPendiente == null) {
            return null;
        }
        Bala bala = disparoPendiente;
        disparoPendiente = null;
        return bala;
    }

    @Override
    public void recibirDano(int dano){
        if (dano < 0) {
            throw new DanoNegativoError();
        }
        vida -= dano;
        if(vida <= 0){
            activo = false;
        }
    }

    public boolean estaActivo() {
        return activo;
    }

    @Override
    public abstract void aceptar(Visitor visitor);

    @Override
    public boolean permitePasoCon(TerrenoStrategy terreno) {
        return terreno.permitePasoDe(this);
    }

    @Override
    public void colocarEn(Tablero tablero) {
        aceptar(tablero);
    }
}
