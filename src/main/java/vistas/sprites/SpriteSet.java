package vistas.sprites;

public record SpriteSet(IdSprite framePrincipal, IdSprite frameAlternativo) {
    public IdSprite seleccionar(boolean cuadroAlterno) {
        return cuadroAlterno ? frameAlternativo : framePrincipal;
    }
}
