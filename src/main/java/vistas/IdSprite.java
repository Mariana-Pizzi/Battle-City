package vistas;

public enum IdSprite {
    BASE("imagenes/base20x20.png"),
    BRICK("imagenes/BrickBlock20x20.png"),
    STEEL("imagenes/SteelBlock20x20.png"),
    WATER("imagenes/Water20x20.png"),
    FOREST("imagenes/Forest20x20.png"),

    PLAYER1_FRAME0("imagenes/Player1Tank0_20x20.png"),
    PLAYER1_FRAME1("imagenes/Player1Tank1_20x20.png"),
    PLAYER2_FRAME0("imagenes/Player2Tank0_20x20.png"),
    PLAYER2_FRAME1("imagenes/Player2Tank1_20x20.png"),

    ENEMY_REGULAR0("imagenes/EnemyTankRegular0_20x20.png"),
    ENEMY_REGULAR1("imagenes/EnemyTankRegular1_20x20.png"),
    ENEMY_FAST0("imagenes/EnemyTankFast0_20x20.png"),
    ENEMY_FAST1("imagenes/EnemyTankFast1_20x20.png"),
    ENEMY_HEAVY0("imagenes/EnemyTankHeavy0_20x20.png"),
    ENEMY_HEAVY1("imagenes/EnemyTankHeavy1_20x20.png"),
    ENEMY_POWERFUL0("imagenes/EnemyTankPowerful0_20x20.png"),
    ENEMY_POWERFUL1("imagenes/EnemyTankPowerful1_20x20.png"),

    SHOT("imagenes/Shot.png"),
    TANK_DESTROYED("imagenes/TankDestroyed_20x20.png"),
    INVULNERABLE_RING("imagenes/InvulnerableRing20x20.png"),

    POWERUP_GRENADE("imagenes/PowerUp-Grenade20x20.png"),
    POWERUP_HELMET("imagenes/PowerUp-Helmet20x20.png"),
    POWERUP_SHOVEL("imagenes/PowerUp-Shovel20x20.png"),
    POWERUP_STAR("imagenes/PowerUp-Star20x20.png");

    private final String ruta;

    IdSprite(String ruta) {
        this.ruta = ruta;
    }

    public String getRuta() {
        return ruta;
    }

}
