package modelo.entidades.Bloques;

import modelo.entidades.*;
import modelo.excepciones.ActorNuloError;
import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.*;
import vistas.sprites.IdSprite;

public class Bloque implements Delimitable, Colocable, Destructible {
    public static final Tamano TAMANO = new Tamano(20,20);

    private final Coordenada coordenada;
    private final Tamano tamano;

    private final TerrenoStrategy terreno;
    private final ResistenciaStrategy resistencia;
    private final ImpactoStrategy impacto;
    private final IdSprite spriteId;

    protected Bloque(Coordenada coordenada, TerrenoStrategy terreno, ResistenciaStrategy resistencia, ImpactoStrategy impacto, IdSprite spriteId) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.terreno = terreno;
        this.resistencia = resistencia;
        this.impacto = impacto;
        this.spriteId = spriteId;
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

    public IdSprite getSpriteId() {
        return spriteId;
    }
}
