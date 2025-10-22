package modelo.entidades;

public enum Direccion {
    ARRIBA(0, -1),
    ABAJO(0, 1),
    DERECHA(1, 0),
    IZQUIERDA(-1, 0);

    private final int valorEnX;
    private final int valorEnY;

    Direccion(int valorEnX, int valorEnY) {
        this.valorEnX = valorEnX;
        this.valorEnY = valorEnY;
    }

    public void mover(Coordenada coordenada, double velocidadPx) {
        coordenada.trasladar(valorEnX, valorEnY, velocidadPx);
    }

    public boolean esHorizontal() { return valorEnY == 0; }
    public boolean esVertical()   { return valorEnX == 0; }

    public int getValorEnX() {
        return valorEnX;
    }
    public int getValorEnY() {
        return valorEnY;
    }

    public Coordenada comoVectorUnitario() {
        return new Coordenada(valorEnX, valorEnY);
    }

    public double anguloGrados() {
        if (valorEnY < 0) {
            return 0.0;
        }
        if (valorEnX > 0) {
            return 90.0;
        }
        if (valorEnY > 0) {
            return 180.0;
        }
        if (valorEnX < 0) {
            return 270.0;
        }
        return 0.0;
    }
}
