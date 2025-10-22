package modelo.entidades;

import modelo.excepciones.RectNullError;
import modelo.interfaces.Delimitable;

public class Rect implements Delimitable {
    private final double x;
    private final double y;
    private final double largo;
    private final double ancho;

    public Rect(Coordenada coordenada, Tamano tamano) {
        this.x = coordenada.getX();
        this.y = coordenada.getY();
        this.largo = tamano.getLargo();
        this.ancho = tamano.getAncho();
    }

    public boolean intersecta(Rect otroRect) {
        if (otroRect == null) {
            throw new RectNullError();
        }
        return this.x < otroRect.x + otroRect.ancho &&
                this.x + this.ancho > otroRect.x &&
                this.y < otroRect.y + otroRect.largo &&
                this.y + this.largo > otroRect.y;
    }

    public boolean estaDentroDe(Rect limite) {
        if (limite == null) {
            throw new RectNullError();
        }
        return this.x >= limite.x &&
                this.y >= limite.y &&
                this.x + this.ancho <= limite.x + limite.ancho &&
                this.y + this.largo <= limite.y + limite.largo;
    }

    @Override
    public Rect delimitar() { return this; }
}
