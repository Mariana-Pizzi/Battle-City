package modelo.entidades.terrenoStrategy;

import modelo.entidades.Bala;
import modelo.entidades.TanqueBridge;
import modelo.interfaces.TerrenoStrategy;

public class TerrenoSolido implements TerrenoStrategy {
    public boolean permitePasoDe(TanqueBridge tanque) {
        return false;
    }

    public boolean permitePasoDe(Bala bala) {
        return false;
    }
}
