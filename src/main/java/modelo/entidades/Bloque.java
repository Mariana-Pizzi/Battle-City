package modelo.entidades;

import modelo.excepciones.ActorNuloError;
import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.*;

public class Bloque implements Entidad, Colocable, Destructible {
    public static final Tamano TAMANO = new Tamano(20,20);

    private Coordenada coordenada;
    private Tamano tamano;
    private boolean destruido;

    private TerrenoStrategy terreno;
    private ResistenciaStrategy resistencia;
    private ImpactoStrategy impacto;

    protected Bloque(Coordenada coordenada, TerrenoStrategy terreno, ResistenciaStrategy resistencia, ImpactoStrategy impacto) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.destruido = false;
        this.terreno = terreno;
        this.resistencia = resistencia;
        this.impacto = impacto;
    }

    public boolean permitePasoDe(Transitable transitable) {
        if (transitable == null) {
            throw new ActorNuloError();
        }
        return transitable.permitePasoCon(terreno);
    }

    public ImpactoBloque reaccionarAlImpacto(Bala bala) {
        return impacto.resolverImpacto(this, bala);
    }

    public void destruir() {
        this.destruido = true;
    }

    public boolean estaDestruido() {
        return resistencia.estaDestruido();
    }

    @Override
    public void recibirDano(int dano) {
        resistencia.recibirDano(this, dano);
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
    public Rect delimitar(){
        return new Rect(coordenada, tamano);
    }

    @Override
    public void aceptar(Visitor visitor) {
        if (visitor == null){
            throw new VisitorNuloError();
        }
        visitor.visitarBloque(this);
    }

    @Override
    public void colocarEn(Tablero tablero) {
        aceptar(tablero);
    }
}
