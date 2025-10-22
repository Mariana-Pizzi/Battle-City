package modelo.entidades.tanques;

import modelo.entidades.*;
import modelo.interfaces.TanqueFactory;
import vistas.sprites.AspectoTanque;

public class TanqueJugadorFactory implements TanqueFactory {
    private static final long COOLDOWN_MS = 0;
    private static final int VIDA = 3;
    private static final int VELOCIDAD = 2;
    private static final int FUERZA_DISPARO = 1;

    @Override
    public TanqueBridge crear(Coordenada coordenada) {
        ControlJugador control = new ControlJugador(new Movimiento(), new Disparo(COOLDOWN_MS), new DefensaJugador());
        return new TanqueBridge(coordenada, VIDA, VELOCIDAD, FUERZA_DISPARO, control, AspectoTanque.JUGADOR1);
    }
}