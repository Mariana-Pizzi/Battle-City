package modelo.entidades;

import modelo.interfaces.BloqueFactory;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class BloquesModulo {
    public static Map<String, BloqueFactory> registroPorDefecto() {
        Map<String, BloqueFactory> m = new HashMap<>();
        m.put("brickBlock",  new BloqueLadrilloFactory());
        m.put("steelBlock",  new BloqueAceroFactory());
        m.put("waterBlock",  new BloqueAguaFactory());
        m.put("forestBlock", new BloqueBosqueFactory());
        return Collections.unmodifiableMap(m);
    }
}
