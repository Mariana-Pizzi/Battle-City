package modelo.interfaces;

import modelo.entidades.Coordenada;
import modelo.entidades.powerUps.PowerUp;

public interface PowerUpFactory {
    PowerUp crear(Coordenada coordenada);
}
