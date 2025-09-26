package modelo.entidades;

import java.util.Random;

public class SistemaPowerUps {
    public static final double PROBABILIDAD_APARICION = 0.2;

    private PowerUp powerUpActual;
    private Random random;

    public SistemaPowerUps() {
        this.random = new Random();
        this.powerUpActual = null;
    }

    private PowerUp crearPowerUpAleatorio(Coordenada coordenada) {
        int aleatorio = random.nextInt(3);
        return switch (aleatorio) {
            case 0 -> new PowerUpGranada(coordenada);
            case 1 -> new PowerUpCasco(coordenada);
            default -> new PowerUpEstrella(coordenada);
        };
    }

    public void resolverPowerUpVsJugador(Intersecciones intersecciones, Tablero tablero, Reloj reloj) {
        for (TanqueJugador jugador : tablero.getTanquesJugadores()) {
            if (jugador.estaActivo() && powerUpActual != null) {
                if (intersecciones.intersecta(powerUpActual, jugador)) {
                    powerUpActual.aplicar(jugador, tablero, reloj);
                    powerUpActual = null; //esto porque no se si es uno por nivel o pueden ser varios por nivel ¿?
                }
            }
        }
    }

    public void intentarDropearPowerUp() {
        if (powerUpActual == null && random.nextDouble() < PROBABILIDAD_APARICION) {
            powerUpActual = crearPowerUpAleatorio(Coordenada.aleatoriaEnTablero(random));
        }
    }

}
