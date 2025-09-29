package modelo.interfaces;

import modelo.entidades.*;

public interface ResolucionColisiones {
    public void resolver(Bala unaBala, Bala otraBala);
    public void resolver(Bala bala, Base base);
    public void resolver(Bala bala, Bloque bloque);
   // public void resolver(Bala bala, TanqueBridge enemigo);
    public void resolver(Bala bala, TanqueBridge tanque);
    public boolean resolver(Bloque bloque, TanqueBridge tanque);
}
