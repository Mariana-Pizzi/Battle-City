package modelo.entidades;

import modelo.interfaces.TerrenoStrategy;

public class TerrenoSolido implements TerrenoStrategy {
    public boolean permitePasoDe(TanqueBridge tanque) {
        return false;
    }

    public boolean permitePasoDe(Bala bala) {
        return false;
    }
}
