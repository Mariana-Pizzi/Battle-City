package modelo.entidades;

import modelo.interfaces.PowerUpEfecto;

public class EfectoEstrella implements PowerUpEfecto {
    public static final int DANO_DISPARO = 99;

    @Override
    public void aplicar(TanqueJugador jugador, Tablero tablero, Reloj reloj) {
        jugador.mejorarDisparo(DANO_DISPARO);
    }
}
