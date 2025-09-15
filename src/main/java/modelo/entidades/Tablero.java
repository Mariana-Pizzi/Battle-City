package modelo.entidades;

import modelo.excepciones.CeldaFueraRangoError;

public class Tablero {
    private Grilla grilla;
    private Entidad[][] celdas;

    public Tablero(Grilla grilla) {
        this.grilla = grilla;
        this.celdas = new Entidad[grilla.getCantidadFilas()][grilla.getCantidadColumnas()];
    }

    private void validarCelda(Celda celda) {
        if (celda == null || !grilla.celdaDentroLimite(celda)) {
            throw new CeldaFueraRangoError("Celda fuera de rango: " + celda);
        }
    }

    public Entidad obtenerEntidadEn(Celda celda){
        validarCelda(celda);
        return celdas[celda.getFila()][celda.getColumna()];
    }

    public void colocarEntidadEnCelda(Celda celda, Entidad entidad) {
        validarCelda(celda);
        celda.ocupar();
        celdas[celda.getFila()][celda.getColumna()] = entidad;
    }

}
