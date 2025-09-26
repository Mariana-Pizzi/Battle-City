package modelo.interfaces;

import modelo.entidades.Bloque;

public interface ResistenciaStrategy {
    void recibirDano(Bloque bloque, int dano);
    boolean estaDestruido();
}
