package modelo.entidades.Bloques;

import modelo.interfaces.BloqueFactory;

import java.util.Map;

public class BloquesModulo {
    private final Map<String, BloqueFactory> registro;

    public BloquesModulo() {
        this.registro = Map.of("brickBlock", new BloqueLadrilloFactory(), "steelBlock", new BloqueAceroFactory(), "waterBlock", new BloqueAguaFactory(), "forestBlock", new BloqueBosqueFactory());
    }

    public Map<String, BloqueFactory> registro() {
        return registro;
    }
}
