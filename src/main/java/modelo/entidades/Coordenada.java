package modelo.entidades;

import modelo.excepciones.CoordenadaNulaError;
import modelo.excepciones.VelocidadNegativaError;
import java.util.Random;

public class Coordenada {
    private double x;
    private double y;

    public Coordenada(Random rand) {
        this.x = rand.nextInt(781);
        this.y = rand.nextInt(581);
    }

    public Coordenada(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Coordenada esquinaDesdeCentro() {
        double centroX = 20 / 2.0;
        double centroY = 20 / 2.0;
        return new Coordenada(x - centroX, y - centroY);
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
