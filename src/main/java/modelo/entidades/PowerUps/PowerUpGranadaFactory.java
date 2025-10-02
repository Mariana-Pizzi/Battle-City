package modelo.entidades.PowerUps;

import modelo.entidades.Coordenada;
import modelo.entidades.EfectoGranada;
import modelo.interfaces.PowerUpFactory;

public class PowerUpGranadaFactory implements PowerUpFactory {
    @Override
    public PowerUp crear(Coordenada coordenada) {
        return new PowerUp(coordenada, new EfectoGranada(), "Grenade");
    }
}
