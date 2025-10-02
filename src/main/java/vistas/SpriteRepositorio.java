package vistas;

import javafx.scene.image.Image;
import java.util.EnumMap;
import java.util.Map;

public class SpriteRepositorio {

    private final Map<IdSprite, Image> sprites;

    public SpriteRepositorio() {
        sprites = new EnumMap<>(IdSprite.class);
        for (IdSprite id : IdSprite.values()) {
            sprites.put(id, cargar(id.getRuta()));
        }
    }

    public Image obtener(IdSprite id) {
        return sprites.get(id);
    }

    private Image cargar(String rutaRecurso) {
        var recurso = getClass().getResource("/" + rutaRecurso);
        if (recurso == null) {
            throw new IllegalArgumentException("No se encontró el recurso: " + rutaRecurso);
        }
        return new Image(recurso.toExternalForm(), false);
    }

    private record ParSprites(IdSprite frame0, IdSprite frame1) {}}
