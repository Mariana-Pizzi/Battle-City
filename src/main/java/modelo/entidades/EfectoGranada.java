package modelo.entidades;

import modelo.interfaces.PowerUpEfecto;

public class EfectoGranada implements PowerUpEfecto {

    @Override
    public void aplicar(TanqueBridge jugador, Tablero tablero, Reloj reloj) {
        tablero.destruirEnemigos();
    }
}
