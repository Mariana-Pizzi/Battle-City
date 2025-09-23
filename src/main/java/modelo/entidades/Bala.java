package modelo.entidades;

import modelo.excepciones.*;
import modelo.interfaces.Movible;
import modelo.interfaces.Actualizable;
import modelo.interfaces.Destructible;
import modelo.interfaces.TerrenoStrategy;
import modelo.interfaces.Visitor;

public class Bala extends Actor implements Movible, Actualizable {
    public static final Tamano TAMANO = new Tamano(6, 6);

    private Direccion direccion;
    private int dano;
    private int velocidadPx;
    private boolean activo;

    public Bala(Coordenada coordenada, Direccion direccion, int dano) {
        super(coordenada, TAMANO);
        this.direccion = direccion;
        this.dano = dano;
        this.velocidadPx = 5;
        this.activo = true;
    }

    public void herir(Destructible destructible) {
       destructible.recibirDano(dano);
    }

    public int getDano(){
        return dano;
    }

    public void destruir() {
        this.activo = false;
    }

    public boolean estaActivo() {
        return activo;
    }

    public void mover(double dt) {
        if (dt < 0) throw new NumeroInvalidoError("El tiempo no puede ser negativo");
        getCoordenada().trasladar(direccion.obtenerCoordenadaDeDireccion(), velocidadPx * dt);
    }

    @Override
    public void mover() {
        mover(1.0);
    }

    @Override
    public void actualizar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        double dt = reloj.milisDesdeUltimoAvance() / 1000;
        mover(dt);
    }

    @Override
    public boolean permitePasoCon(TerrenoStrategy strategy) {
        return strategy.permitePasoDe(this);
    }

    @Override
    public void aceptar(Visitor visitor) {
        if (visitor == null){
            throw new VisitorNuloError();
        }
        visitor.visitarBala(this);
    }

}
