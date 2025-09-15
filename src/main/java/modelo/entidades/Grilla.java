package modelo.entidades;

import modelo.excepciones.CeldaFueraRangoError;
import modelo.excepciones.CoordenadasFueraGrillaError;
import modelo.excepciones.NumeroInvalidoError;

public class Grilla {
    private int cantidadColumnas;
    private int cantidadFilas;
    private int tamanoCeldaPixeles;

    public Grilla(int columnas, int filas, int tamanoCelda) {
        if (columnas <= 0 || filas <= 0 || tamanoCelda <= 0) {
            throw new NumeroInvalidoError("columna, fila y tamanoCelda deben ser mayor a 0");
        }
        this.cantidadColumnas = columnas;
        this.cantidadFilas = filas;
        this.tamanoCeldaPixeles = tamanoCelda;
    }
    // Devuelve true si la entidad esta completamente dentro de la grilla
    public boolean entidadDentroDeLimites(Entidad e) {
        return e.getCoordenada().getX() >= 0 &&
                e.getCoordenada().getY() >= 0 &&
                e.getCoordenada().getX() + e.getTamano().getAncho() <= cantidadColumnas * (double) tamanoCeldaPixeles &&
                e.getCoordenada().getY() + e.getTamano().getLargo() <= cantidadFilas * (double) tamanoCeldaPixeles;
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

    private void validarCelda(Celda celda) {
        if(!celdaDentroLimite(celda)){
            throw new CeldaFueraRangoError("Celda fuera de rango" + celda);
        }
    }

    public int getTamanoCeldaPixeles(){
        return tamanoCeldaPixeles;
    }

    public int getCantidadColumnas(){
        return cantidadColumnas;
    }

    public int getCantidadFilas() {
        return cantidadFilas;
    }

}
