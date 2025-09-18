package modelo.entidades;

public class Coordenada {
    private double x;
    private double y;
    public Coordenada(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public boolean estaEnMismoLugar(Coordenada otraCoordenada) {
        return this.x == otraCoordenada.x && this.y == otraCoordenada.y;
    }

    public void trasladar(Coordenada otraCoordenada, int velocidadPx) {
        this.x += otraCoordenada.x * velocidadPx;
        this.y += otraCoordenada.y * velocidadPx;
    }

    public void trasladar(Coordenada otraCoordenada, double velocidadPx) {
        this.x += otraCoordenada.x * velocidadPx;
        this.y += otraCoordenada.y * velocidadPx;
    }

    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
}
