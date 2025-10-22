package modelo.interfaces;

import modelo.entidades.Tablero;

public interface Colocable extends Posicionable, Visitable {
    void colocarEn(Tablero tablero);
}
