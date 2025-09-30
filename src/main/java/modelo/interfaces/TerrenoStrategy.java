package modelo.interfaces;

import modelo.entidades.Bala;
import modelo.entidades.TanqueBridge;

public interface TerrenoStrategy {
    public boolean permitePasoDe(TanqueBridge t);
    public boolean permitePasoDe(Bala b);
}
