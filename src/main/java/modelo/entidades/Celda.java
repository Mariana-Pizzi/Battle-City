package modelo.entidades;

import modelo.excepciones.CeldaOcupadaError;
import modelo.excepciones.NumeroInvalidoError;

public class Celda {
    private final int fila;
    private final int columna;
    private boolean ocupado;

    public Celda(int fila, int columna) {
        if(fila < 0 || columna < 0){
            throw new NumeroInvalidoError("La fila/columna no pueden ser negativas");
        }
        this.fila = fila;
        this.columna = columna;
        this.ocupado = false;
    }

    public void ocupar(){
        if(ocupado){
            throw new CeldaOcupadaError("La celda (" + fila + "," + columna + ") esta ocupada");
        }
        ocupado = true;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }
}
