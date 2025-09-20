package modelo.entidades;

import modelo.excepciones.CoordenadaNulaError;
import modelo.excepciones.VelocidadNegativaError;

public class Coordenada {
    private double x;
    private double y;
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

    public void trasladar(Coordenada otraCoordenada, int velocidadPx) {
        if (otraCoordenada == null) {
            throw new CoordenadaNulaError();
        }
        if (velocidadPx < 0) {
            throw new VelocidadNegativaError();
        }
        this.x += otraCoordenada.x * velocidadPx;
        this.y += otraCoordenada.y * velocidadPx;
    }

    public void trasladar(Coordenada otraCoordenada, double velocidadPx) {
        //refactor
        if (otraCoordenada == null) {
            throw new CoordenadaNulaError();
        }
        if (velocidadPx < 0) {
            throw new VelocidadNegativaError();
        }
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
