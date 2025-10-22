package modelo.entidades.Bloques;

import modelo.interfaces.BloqueFactory;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class BloquesModulo {
    private final Map<String, BloqueFactory> registro;

    public BloquesModulo() {
        Map<String, BloqueFactory> m = new HashMap<>();
        m.put("brickBlock",  new BloqueLadrilloFactory());
        m.put("steelBlock",  new BloqueAceroFactory());
        m.put("waterBlock",  new BloqueAguaFactory());
        m.put("forestBlock", new BloqueBosqueFactory());
        this.registro = Collections.unmodifiableMap(m);
    }

    public Map<String, BloqueFactory> registro() {
        return registro;
    }
}
