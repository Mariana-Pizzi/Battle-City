package modelo.interfaces;

import modelo.entidades.Coordenada;
import modelo.entidades.Tamano;

public interface Posicionable {
    Tamano getTamano();
    Coordenada getCoordenada();
}
