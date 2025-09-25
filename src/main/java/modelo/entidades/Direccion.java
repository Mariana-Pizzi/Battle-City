package modelo.entidades;

public enum Direccion {
    ARRIBA(0, -1),
    ABAJO(0, 1),
    DERECHA(1, 0),
    IZQUIERDA(-1, 0);

    private int valorEnX;
    private int valorEnY;

    Direccion(int valorEnX, int valorEnY) {
        this.valorEnX = valorEnX;
        this.valorEnY = valorEnY;
    }

    public void mover(Coordenada coordenada, double velocidadPx) {
        coordenada.trasladar(valorEnX, valorEnY, velocidadPx);
    }
}
