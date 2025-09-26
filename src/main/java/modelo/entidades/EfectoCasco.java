package modelo.entidades;

import modelo.interfaces.PowerUpEfecto;

public class EfectoCasco implements PowerUpEfecto {
    public static final long DURACION = 10_000;

    @Override
    public void aplicar(TanqueJugador jugador, Tablero tablero, Reloj reloj) {
        jugador.hacerInvulnerable(DURACION, reloj);
    }
}
