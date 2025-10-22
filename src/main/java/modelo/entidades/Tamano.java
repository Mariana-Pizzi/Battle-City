package modelo.entidades;

import modelo.excepciones.NumeroInvalidoError;

public class Tamano {
    private final int ancho;
    private final int largo;

    public Tamano(int ancho, int largo) {
        if (ancho < 0 || largo < 0) {
            throw new NumeroInvalidoError("El ancho y largo deben ser positivos");
        }
        this.ancho = ancho;
        this.largo = largo;
    }

    public int getAncho() {
        return ancho;
    }

    public int getLargo() {
        return largo;
    }
}
