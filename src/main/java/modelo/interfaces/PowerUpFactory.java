package modelo.interfaces;

import modelo.entidades.Coordenada;
import modelo.entidades.PowerUps.PowerUp;

public interface PowerUpFactory {
    PowerUp crear(Coordenada coordenada);
}
