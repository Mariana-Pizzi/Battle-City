package modelo.entidades;

public class Tamano {
    private int ancho;
    private int largo;
//verificar que no sean negativos
    public Tamano(int ancho, int largo) {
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
