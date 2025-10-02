package modelo.entidades.Tanques;

import modelo.entidades.*;
import modelo.interfaces.TanqueFactory;
import vistas.sprites.AspectoTanque;

public class TanquePotenteFactory implements TanqueFactory {
    private static final int VIDA = 1;
    private static final int VELOCIDAD = 2;
    private static final int FUERZA_DISPARO = 1;
    private static final long COOLDOWN_MS = 1000;

    @Override
    public TanqueBridge crear(Coordenada coordenada) {
        ControlEnemigo control = new ControlEnemigo( new Movimiento(), new Disparo(COOLDOWN_MS), new IAEstadoSimple());
        return new TanqueBridge(coordenada, VIDA, VELOCIDAD, FUERZA_DISPARO, control, AspectoTanque.ENEMIGO_POTENTE);
    }
}
