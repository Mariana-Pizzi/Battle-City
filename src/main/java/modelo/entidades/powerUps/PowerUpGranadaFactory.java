package modelo.entidades.powerUps;

import modelo.entidades.Coordenada;
import modelo.entidades.EfectoGranada;
import modelo.interfaces.PowerUpFactory;
import vistas.sprites.IdSprite;

public class PowerUpGranadaFactory implements PowerUpFactory {
    @Override
    public PowerUp crear(Coordenada coordenada) {
        return new PowerUp(coordenada, new EfectoGranada(), IdSprite.POWERUP_GRENADE);
    }
}
