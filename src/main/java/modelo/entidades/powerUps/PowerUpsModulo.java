package modelo.entidades.powerUps;

import modelo.interfaces.PowerUpFactory;

import java.util.Map;

public class PowerUpsModulo {
    private final Map<String, PowerUpFactory> registro;

    public PowerUpsModulo() {
        this.registro = Map.of("granada", new PowerUpGranadaFactory(), "casco", new PowerUpCascoFactory(), "estrella", new PowerUpEstrellaFactory());
    }

    public Map<String, PowerUpFactory> registro() {
        return registro;
    }
}
