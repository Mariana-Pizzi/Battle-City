package vistas.sprites;

import javafx.scene.image.Image;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class AtlasDeSprites {
    private final Map<IdSprite, Image> cache = new EnumMap<>(IdSprite.class);

    public Image get(IdSprite sprite) {
        return cache.computeIfAbsent(sprite, this::cargar);
    }

    private Image cargar(IdSprite sprite) {
        String ruta = "/" + sprite.getRuta();
        try (var in = getClass().getResourceAsStream(ruta)) {
            return (in == null) ? null : new Image(in);
        } catch (Exception e) {
            return null;
        }
    }
}
