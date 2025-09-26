package modelo.entidades;

public class PowerUpCasco extends PowerUp{
    public PowerUpCasco(Coordenada coordenada){
        super(coordenada);
    }

    @Override
    public void aplicar(TanqueJugador jugador, Tablero tablero, Reloj reloj) {
        if(estaActivo()) {
            jugador.hacerInvulnerable(10_000, reloj); //10s
            consumir();
        }
    }
}
