package modelo.entidades;

import modelo.excepciones.NumeroInvalidoError;

public record Tamano(int ancho, int largo) {
    public Tamano {
        if (ancho < 0 || largo < 0) {
            throw new NumeroInvalidoError("El ancho y largo deben ser positivos");
        }
    }
}
