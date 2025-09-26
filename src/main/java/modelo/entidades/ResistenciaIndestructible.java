package modelo.entidades;

import modelo.interfaces.ResistenciaStrategy;

public class ResistenciaIndestructible implements ResistenciaStrategy {
    @Override
    public void recibirDano(Bloque bloque, int dano) {
        //nada
    }

    @Override
    public boolean estaDestruido() {
        return false;
    }
}
