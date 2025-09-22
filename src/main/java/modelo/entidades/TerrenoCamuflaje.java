package modelo.entidades;

import modelo.interfaces.TerrenoStrategy;

public class TerrenoCamuflaje implements TerrenoStrategy {
    public boolean permitePasoDe(Tanque tanque) {
        return true;
    }

    public boolean permitePasoDe(Bala bala) {
        return true;
    }
}
