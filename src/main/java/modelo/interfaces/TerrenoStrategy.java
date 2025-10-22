package modelo.interfaces;

import modelo.entidades.Bala;
import modelo.entidades.TanqueBridge;

public interface TerrenoStrategy {
    boolean permitePasoDe(TanqueBridge t);
    boolean permitePasoDe(Bala b);
}
