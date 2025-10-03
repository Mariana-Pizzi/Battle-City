package modelo.entidades.Tanques;

import modelo.entidades.*;
import modelo.interfaces.TanqueFactory;
import vistas.sprites.AspectoTanque;

public class TanqueBlindadoFactory implements TanqueFactory {
    private static final int VIDA = 3;
    private static final int VELOCIDAD = 2;
    private static final int FUERZA_DISPARO = 1;
    private static final long COOLDOWN_MS = 2000;

    @Override
    public TanqueBridge crear(Coordenada coordenada) {
        ControlEnemigo control = new ControlEnemigo( new Movimiento(), new Disparo(COOLDOWN_MS), new IAEstadoSimple());
        return new TanqueBridge(coordenada, VIDA, VELOCIDAD, FUERZA_DISPARO, control, AspectoTanque.ENEMIGO_BLINDADO, EventoSonido.IMPACTO_TANQUE_BLINDADO);
    }
}
