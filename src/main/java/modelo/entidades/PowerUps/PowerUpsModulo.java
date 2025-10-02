package modelo.entidades.PowerUps;

import modelo.interfaces.PowerUpFactory;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class PowerUpsModulo {
    private final Map<String, PowerUpFactory> registro;

    public PowerUpsModulo() {
        Map<String, PowerUpFactory> m = new HashMap<>();
        m.put("granada", new PowerUpGranadaFactory());
        m.put("casco",   new PowerUpCascoFactory());
        m.put("estrella",new PowerUpEstrellaFactory());
        this.registro = Collections.unmodifiableMap(m);
    }

    public Map<String, PowerUpFactory> registro() {
        return registro;
    }
}
