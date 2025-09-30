package modelo.interfaces;

import modelo.entidades.Coordenada;
import modelo.entidades.PowerUp;

public interface PowerUpFactory {
    PowerUp crear(Coordenada coordenada);
}
