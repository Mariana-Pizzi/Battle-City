package modelo.entidades;

import modelo.excepciones.DanoNegativoError;
import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.Colocable;
import modelo.interfaces.Destructible;
import modelo.interfaces.Entidad;
import modelo.interfaces.Visitor;

public class Base implements Destructible, Entidad, Colocable {
    public static final Tamano TAMANO = new Tamano(20, 20);

    private Coordenada coordenada;
    private Tamano tamano;
    private boolean destruida;
    private int vida;
    private RegistroEventos eventos;

    public Base(Coordenada coordenada) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.destruida = false;
        this.vida = 1;
    }

    public boolean estaDestruida() {
        return destruida;
    }

    public void setRegistroEventos(RegistroEventos eventos) {
        this.eventos = eventos;
    }

    @Override
    public void recibirDano(int dano) {
        if (dano < 0) {
            throw new DanoNegativoError();
        }
        vida -= dano;
        destruida = true;
        if (eventos != null) {
            eventos.registrar(EventoSonido.BASE_DESTRUIDA);
        }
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
    public Rect delimitar() {
        return new Rect(coordenada, tamano);
    }

    @Override
    public void aceptar(Visitor visitor) {
        if (visitor == null) {
            throw new VisitorNuloError();
        }
        visitor.visitarBase(this);
    }

    @Override
    public void colocarEn(Tablero tablero) {
        aceptar(tablero);
    }
}
