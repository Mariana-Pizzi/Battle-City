package modelo.interfaces;

import modelo.entidades.Coordenada;
import modelo.entidades.Direccion;

public interface ComportamientoMovimiento {
    void mover(Coordenada coordenada, Direccion direccion, int velocidadPx);
}
