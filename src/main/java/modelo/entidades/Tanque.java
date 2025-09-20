package modelo.entidades;

import modelo.excepciones.DanoNegativoError;
import modelo.excepciones.DireccionNulaError;
import modelo.excepciones.TanqueNoExiste;
import modelo.interfaces.*;

public abstract class Tanque extends Actor implements Movible, Disparable, Destructible, Direccionable {
    public static final Tamano TAMANO = new Tamano(20,20);

    protected Direccion direccion;
    protected int velocidadPx;
    protected int vida;
    protected Bala balaActiva;

    protected boolean activo;
    protected int fuerzaDisparo;
    private boolean detenidoEnAgua;
    private boolean detenidoEnAcero;
    private boolean detenidoEnLadrillo;

    public Tanque(Coordenada coordenada, int vida) {
        super(coordenada, TAMANO);
        this.vida = vida;
        this.activo = true;
        this.direccion = Direccion.ARRIBA;
        this.velocidadPx = 2;
        this.fuerzaDisparo = 1;
        this.detenidoEnAgua = true;
        this.detenidoEnAcero = true;
        this.detenidoEnLadrillo = true;
    }

    @Override
    public void cambiarDireccion(Direccion direccion) {
        if (direccion == null) {
            throw new DireccionNulaError();
        }
        if(!activo){
            throw new TanqueNoExiste("Tanque muerto");
        }
        this.direccion = direccion;
        mover();
    }

    @Override
    public void mover() {
        getCoordenada().trasladar(direccion.obtenerCoordenadaDeDireccion(), velocidadPx);
    }

    @Override
    public boolean puedeDisparar() {
        return balaActiva == null || !balaActiva.estaActivo();
    }

    @Override
    public void disparar() {
        if (puedeDisparar()) {
            balaActiva = new Bala(getCoordenada(), direccion, fuerzaDisparo);
        }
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

    @Override
    public boolean bloqueadoPorAgua(){
        return true;
    }

    @Override
    public boolean bloqueadoPorAcero(){
        return true;
    }

    @Override
    public boolean bloqueadoPorLadrillo(){
        return true;
    }

    public boolean estaActivo() {
        return activo;
    }

    @Override
    public abstract void aceptar(RegistroTablero r);

}
