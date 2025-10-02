package modelo.entidades;

import modelo.interfaces.PowerUpFactory;

public class PowerUpCascoFactory implements PowerUpFactory {
    @Override
    public PowerUp crear(Coordenada coordenada){
        return new PowerUp(coordenada, new EfectoCasco(), "Helmet");
    }
}