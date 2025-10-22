package modelo.entidades.ResistenciaStrategy;

import modelo.interfaces.ResistenciaStrategy;

public class ResistenciaIndestructible implements ResistenciaStrategy {
    @Override
    public void recibirDano(int dano) {
        //nada
    }

    @Override
    public boolean estaDestruido() {
        return false;
    }
}
