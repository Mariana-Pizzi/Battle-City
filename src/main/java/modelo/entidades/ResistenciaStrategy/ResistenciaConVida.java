package modelo.entidades.ResistenciaStrategy;

import modelo.entidades.Bloques.Bloque;
import modelo.interfaces.ResistenciaStrategy;

public class ResistenciaConVida implements ResistenciaStrategy {
    private int vida;

    public ResistenciaConVida(int vida) {
        this.vida = vida;
    }

    @Override
    public void recibirDano(Bloque bloque, int dano) {
        vida -= dano;
    }

    @Override
    public boolean estaDestruido() {
        return vida <= 0;
    }
}
