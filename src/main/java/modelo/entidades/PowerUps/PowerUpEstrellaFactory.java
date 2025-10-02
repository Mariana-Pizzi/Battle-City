package modelo.entidades.PowerUps;

import modelo.entidades.Coordenada;
import modelo.entidades.EfectoEstrella;
import modelo.interfaces.PowerUpFactory;

public class PowerUpEstrellaFactory implements PowerUpFactory {
    @Override
    public PowerUp crear(Coordenada coordenada) {
        return new PowerUp(coordenada, new EfectoEstrella(), "Star");
    }
}
