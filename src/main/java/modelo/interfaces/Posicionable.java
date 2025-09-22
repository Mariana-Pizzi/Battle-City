package modelo.interfaces;

import modelo.entidades.Coordenada;
import modelo.entidades.Tamano;

public interface Posicionable {
    public Tamano getTamano();
    public Coordenada getCoordenada();
}
