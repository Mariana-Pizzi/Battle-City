package modelo.entidades;

import modelo.excepciones.*;
import modelo.interfaces.Movible;
import modelo.interfaces.RegistroTablero;

public class Bala extends Actor implements Movible {
    public static final Tamano TAMANO = new Tamano(6, 6);

    private Direccion direccion;
    private int dano;
    private int velocidadPx;
    private boolean detenidoEnAgua;
    private boolean detenidoEnAcero;
    private boolean detenidoEnLadrillo;
    private boolean activo;

    public Bala(Coordenada coordenada, Direccion direccion, int dano) {
        super(coordenada, TAMANO);
        this.direccion = direccion;
        this.dano = dano;
        this.velocidadPx = 5;
        this.detenidoEnAgua = false;
        this.detenidoEnAcero = true;
        this.detenidoEnLadrillo = true;
        this.activo = true;
    }

    public void actualizar(Tablero tablero, Reloj reloj) {
        if (tablero == null) {
            throw new TableroNuloError();
        }
        if (reloj == null) {
            throw new RelojNuloError();
        }
        double dt = reloj.milisDesdeUltimoAvance() / 1000;
        mover(dt);
    }

    public void mover(double dt) {
        if (dt < 0) throw new NumeroInvalidoError("El tiempo no puede ser negativo");
        getCoordenada().trasladar(direccion.obtenerCoordenadaDeDireccion(), velocidadPx * dt);
    }

    @Override
    public void mover() {
        mover(1.0);
    }

    public void herir(Tanque t) {
        if (t == null) {
            throw new TanqueNuloError();
        }
        t.recibirDano(dano);
    }

    public void destruir() {
        this.activo = false;
    }

    public int getDano(){
        return dano;
    }

    public boolean estaActivo() {
        return activo;
    }

    @Override
    public boolean bloqueadoPorAgua(){
        return false;
    }

    @Override
    public boolean bloqueadoPorAcero(){
        return true;
    }

    @Override
    public boolean bloqueadoPorLadrillo(){
        return true;
    }

    @Override
    public void aceptar(RegistroTablero registro) {
        if (registro == null){
            throw new RegistroNuloError();
        }
        registro.registrar(this);
    }

}
