package modelo.entidades;

import modelo.interfaces.PowerUpFactory;

public class PowerUpEstrellaFactory implements PowerUpFactory {
    @Override
    public PowerUp crear(Coordenada coordenada) {
        return new PowerUp(coordenada, new EfectoEstrella(), "Star");
    }
}
