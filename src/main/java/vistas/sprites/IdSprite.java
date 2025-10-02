package vistas.sprites;

public enum IdSprite {
    BASE("imagenes/base20x20.png"),
    BRICK("imagenes/Bloques/BrickBlock20x20.png"),
    STEEL("imagenes/Bloques/SteelBlock20x20.png"),
    WATER("imagenes/Bloques/Water20x20.png"),
    FOREST("imagenes/Bloques/Forest20x20.png"),

    PLAYER1_FRAME0("imagenes/jugadores/Player1Tank0_20x20.png"),
    PLAYER1_FRAME1("imagenes/jugadores/Player1Tank1_20x20.png"),
    PLAYER2_FRAME0("imagenes/jugadores/Player2Tank0_20x20.png"),
    PLAYER2_FRAME1("imagenes/jugadores/Player2Tank1_20x20.png"),

    ENEMY_REGULAR0("imagenes/Enemigos/EnemyTankRegular0_20x20.png"),
    ENEMY_REGULAR1("imagenes/Enemigos/EnemyTankRegular1_20x20.png"),
    ENEMY_FAST0("imagenes/Enemigos/EnemyTankFast0_20x20.png"),
    ENEMY_FAST1("imagenes/Enemigos/EnemyTankFast1_20x20.png"),
    ENEMY_HEAVY0("imagenes/Enemigos/EnemyTankHeavy0_20x20.png"),
    ENEMY_HEAVY1("imagenes/Enemigos/EnemyTankHeavy1_20x20.png"),
    ENEMY_POWERFUL0("imagenes/Enemigos/EnemyTankPowerful0_20x20.png"),
    ENEMY_POWERFUL1("imagenes/Enemigos/EnemyTankPowerful1_20x20.png"),

    SHOT("imagenes/Shot.png"),
    TANK_DESTROYED("imagenes/TankDestroyed_20x20.png"),
    INVULNERABLE_RING("imagenes/PowerUps/InvulnerableRing20x20.png"),

    POWERUP_GRENADE("imagenes/PowerUps/PowerUp-Grenade20x20.png"),
    POWERUP_HELMET("imagenes/PowerUps/PowerUp-Helmet20x20.png"),
    POWERUP_SHOVEL("imagenes/PowerUps/PowerUp-Shovel20x20.png"),
    POWERUP_STAR("imagenes/PowerUps/PowerUp-Star20x20.png");

    private final String ruta;

    IdSprite(String ruta) {
        this.ruta = ruta;
    }

    public String getRuta() {
        return ruta;
    }

}
