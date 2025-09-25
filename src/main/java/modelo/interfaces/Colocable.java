package modelo.interfaces;

import modelo.entidades.Tablero;

public interface Colocable extends Posicionable, Visitable {
    public void colocarEn(Tablero tablero);
}
