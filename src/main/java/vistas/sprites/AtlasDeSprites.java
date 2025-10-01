package vistas.sprites;

import javafx.scene.image.Image;

import java.util.HashMap;
import java.util.Map;

public class AtlasDeSprites {
    private final Map<String, Image> cache = new HashMap<>();

    public Image get(String ruta) {
        return cache.computeIfAbsent(ruta, this::cargar);
    }

    private Image cargar(String ruta) {
        try (var in = getClass().getResourceAsStream(ruta)) {
            return (in == null) ? null : new Image(in);
        } catch (Exception e) {
            return null;
        }
    }
}
