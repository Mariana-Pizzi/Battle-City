package modelo.entidades.powerUps;

import modelo.entidades.Coordenada;
import modelo.entidades.EfectoEstrella;
import modelo.interfaces.PowerUpFactory;
import vistas.sprites.IdSprite;

public class PowerUpEstrellaFactory implements PowerUpFactory {
    @Override
    public PowerUp crear(Coordenada coordenada) {
        return new PowerUp(coordenada, new EfectoEstrella(), IdSprite.POWERUP_STAR);
    }
}
