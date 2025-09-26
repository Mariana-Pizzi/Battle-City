package modelo.entidades;

public class PowerUpEstrella extends PowerUp{
    public PowerUpEstrella(Coordenada coordenada){
        super(coordenada);
    }

    @Override
    public void aplicar(TanqueJugador jugador, Tablero tablero, Reloj reloj) {
        if(estaActivo()) {
            jugador.mejorarDisparo(99);
            consumir();
        }
    }
}
