package vistas.sprites;

public enum AspectoTanque {
    JUGADOR1(new SpriteSet(IdSprite.PLAYER1_FRAME0, IdSprite.PLAYER1_FRAME1)),
    JUGADOR2(new SpriteSet(IdSprite.PLAYER2_FRAME0, IdSprite.PLAYER2_FRAME1)),
    ENEMIGO_REGULAR(new SpriteSet(IdSprite.ENEMY_REGULAR0, IdSprite.ENEMY_REGULAR1)),
    ENEMIGO_RAPIDO(new SpriteSet(IdSprite.ENEMY_FAST0, IdSprite.ENEMY_FAST1)),
    ENEMIGO_POTENTE(new SpriteSet(IdSprite.ENEMY_POWERFUL0, IdSprite.ENEMY_POWERFUL1)),
    ENEMIGO_BLINDADO(new SpriteSet(IdSprite.ENEMY_HEAVY0, IdSprite.ENEMY_HEAVY1));

    private final SpriteSet sprites;

    AspectoTanque(SpriteSet sprites) {
        this.sprites = sprites;
    }

    public SpriteSet sprites() {
        return sprites;
    }
}
