package modelo.interfaces;

import modelo.entidades.Bala;

public interface Disparable {
    public boolean puedeDisparar();
    public Bala disparar();
    public Bala consumirDisparoPendiente();
}
