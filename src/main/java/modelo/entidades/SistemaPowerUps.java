package modelo.entidades;

import modelo.entidades.powerUps.PowerUp;
import modelo.entidades.powerUps.PowerUpsModulo;
import modelo.interfaces.PowerUpFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class SistemaPowerUps {
    public static final double PROBABILIDAD_APARICION = 0.2;

    private PowerUp powerUpActual;
    private final Random random;
    private final Map<String, PowerUpFactory> registro;

    public SistemaPowerUps() {
        this.random = new Random();
        this.powerUpActual = null;
        this.registro = new PowerUpsModulo().registro();
    }

    private PowerUp crearPowerUpAleatorio() {
        if (registro.isEmpty()) {
            return null;
        }
        Coordenada coordenada = new Coordenada(random);
        List<String> keys = new ArrayList<>(registro.keySet());
        String k = keys.get(random.nextInt(keys.size()));
        return registro.get(k).crear(coordenada);
    }

    public void resolverPowerUpVsJugador(Intersecciones intersecciones, Tablero tablero, Reloj reloj) {
        for (TanqueBridge jugador : tablero.getTanquesJugadores()) {
            if (jugador.estaActivo() && powerUpActual != null) {
                if (intersecciones.intersecta(powerUpActual, jugador)) {
                    powerUpActual.aplicar(jugador, tablero, reloj);
                    powerUpActual = null;
                }
            }
        }
    }

    public void intentarDropearPowerUp() {
        if (powerUpActual == null && random.nextDouble() < PROBABILIDAD_APARICION) {
            powerUpActual = crearPowerUpAleatorio();
        }
    }

    public PowerUp getPowerUpActual() {
        return powerUpActual;
    }
}
