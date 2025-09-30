package modelo.entidades;

import modelo.interfaces.ComportamientoMovimiento;

public class Movimiento implements ComportamientoMovimiento {
    @Override
    public void mover(Coordenada cor, Direccion dir, int velocidadPx) {
        dir.mover(cor, velocidadPx);
    }
}
