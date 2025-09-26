package modelo.entidades;

import modelo.excepciones.CoordenadaNulaError;
import modelo.excepciones.VelocidadNegativaError;
import java.util.Random;

public class Coordenada {
    private double x;
    private double y;

    public static Coordenada aleatoriaEnTablero(Random rand) {
        int x = rand.nextInt(781);
        int y = rand.nextInt(581);
        return new Coordenada(x,y);
    }

    public Coordenada(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public boolean estaEnMismoLugar(Coordenada otraCoordenada) {
        if (otraCoordenada == null) {
            throw new CoordenadaNulaError();
        }
        return this.x == otraCoordenada.x && this.y == otraCoordenada.y;
    }

    public void trasladar(int x, int y, double velocidadPx) {
        if (velocidadPx < 0) {
            throw new VelocidadNegativaError();
        }
        this.x += x * velocidadPx;
        this.y += y * velocidadPx;
    }

    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
}
