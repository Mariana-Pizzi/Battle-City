package modelo.entidades;

import modelo.excepciones.ActorNuloError;
import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.Entidad;
import modelo.interfaces.TerrenoStrategy;
import modelo.interfaces.Transitable;
import modelo.interfaces.Visitor;

public abstract class Bloque implements Entidad {
    public static final Tamano TAMANO = new Tamano(20,20);

    private Coordenada coordenada;
    private Tamano tamano;
    private boolean destruido;
    private TerrenoStrategy terreno;

    protected Bloque(Coordenada coordenada, TerrenoStrategy terreno) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.destruido = false;
        this.terreno = terreno;
    }

    public boolean permitePasoDe(Transitable transitable) {
        if (transitable == null) {
            throw new ActorNuloError();
        }
        return transitable.permitePasoCon(terreno);
    }

    public abstract ImpactoBloque reaccionarAlImpacto(Bala bala);

    public void destruir() {
        destruido = true;
    }

    public boolean estaDestruido() {
        return destruido;
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {
        return tamano;
    }

    @Override
    public Rect delimitador(){
        return new Rect(coordenada, tamano);
    }

    @Override
    public void aceptar(Visitor visitor) {
        if (visitor == null){
            throw new VisitorNuloError();
        }
        visitor.visitarBloque(this);
    }
}
