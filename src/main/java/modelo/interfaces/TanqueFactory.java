package modelo.interfaces;

import modelo.entidades.Coordenada;
import modelo.entidades.TanqueBridge;

public interface TanqueFactory {
    TanqueBridge crear(Coordenada coordenada);
}
