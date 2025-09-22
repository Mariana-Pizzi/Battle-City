package modelo.interfaces;

import modelo.entidades.Coordenada;
import modelo.entidades.Rect;
import modelo.entidades.Tamano;

public interface Entidad {
    public Tamano getTamano();
    public Coordenada getCoordenada();
    public void aceptar(RegistroTablero registro);
    public Rect hitbox();
}
