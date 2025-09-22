package modelo.entidades;

import modelo.excepciones.CoordenadasFueraGrillaError;
import modelo.excepciones.NumeroInvalidoError;
import modelo.interfaces.Delimitable;


public class Grilla {
    public static final Coordenada COORDENADA = new Coordenada(0, 0);

    private int cantidadColumnas;
    private int cantidadFilas;
    private int tamanoCeldaPixeles;
    private Tamano tamano;

    public Grilla() {
        this.cantidadColumnas = 40;
        this.cantidadFilas = 30;
        this.tamanoCeldaPixeles = 20;
        this.tamano = new Tamano(cantidadColumnas * tamanoCeldaPixeles, cantidadFilas * tamanoCeldaPixeles);
    }
    // Devuelve true si la entidad esta completamente dentro de la grilla
    public boolean entidadDentroDeLimites(Delimitable e) {
        Rect rect = e.delimitador();
        Rect limites = new Rect(COORDENADA, tamano);
        return rect.estaDentroDe(limites);
    }

    public boolean dentroDeLimites(int fila, int columna) {
        return fila >= 0 && columna >= 0 &&
                fila < cantidadFilas && columna < cantidadColumnas;
    }

    public boolean celdaDentroLimite(Celda celda) {
        return celda != null && dentroDeLimites(celda.getFila(), celda.getColumna());
    }


    //Devuelve un objeto Celda según la coordenada en la que se encuentre
    public Celda conversionCelda(double posicionX, double posicionY) {
        if (posicionX < 0 || posicionY < 0){
            throw new NumeroInvalidoError("Coordenadas negativas: (" + posicionX + ", " + posicionY + ")");
        }
        int columna = (int) Math.floor(posicionX / tamanoCeldaPixeles);
        int fila = (int) Math.floor(posicionY / tamanoCeldaPixeles);
        if(!dentroDeLimites(fila, columna)){
            throw new CoordenadasFueraGrillaError("Coordenadas fuera de grilla");
        }
        return new Celda(fila, columna);
    }

}
