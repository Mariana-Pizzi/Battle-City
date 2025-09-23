package modelo.interfaces;

import modelo.entidades.Bala;
import modelo.entidades.Base;
import modelo.entidades.Bloque;
import modelo.entidades.Tanque;

public interface ResolucionColisiones {
    public void resolver(Bala unaBala, Bala otraBala);
    public void resolver(Bala bala, Base base);
    public void resolver(Bala bala, Bloque bloque);
    public void resolver(Bala bala, Tanque tanque);
    public boolean resolver(Bloque bloque, Tanque tanque);
}
