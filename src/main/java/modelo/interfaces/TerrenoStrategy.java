package modelo.interfaces;

import modelo.entidades.Bala;
import modelo.entidades.Tanque;

public interface TerrenoStrategy {
    public boolean permitePasoDe(Tanque t);
    public boolean permitePasoDe(Bala b);
}
