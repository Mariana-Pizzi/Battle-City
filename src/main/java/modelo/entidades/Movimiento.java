package modelo.entidades;

import modelo.interfaces.ComportamientoMovimiento;

public class Movimiento implements ComportamientoMovimiento {
    @Override
    public void mover(TanqueBridge tanque) {
        tanque.solicitarMovimiento();
    }
}
