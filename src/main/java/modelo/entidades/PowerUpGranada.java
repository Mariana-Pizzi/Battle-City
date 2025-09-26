package modelo.entidades;

public class PowerUpGranada extends PowerUp{
    public PowerUpGranada(Coordenada coordenada) {
        super(coordenada);
    }

    @Override
    public void aplicar(TanqueJugador jugador, Tablero tablero, Reloj reloj) {
        if(estaActivo()) {
            tablero.destruirEnemigos();
            consumir();
        }
    }
}
