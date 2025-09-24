package modelo.entidades;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TableroTest {
    static class RelojFijo extends Reloj {
        private final long now;
        RelojFijo(long now) { this.now = now; }
        @Override public double milisDesdeUltimoAvance() { return 0.0; }
        @Override public long tiempoActualNanos() { return now; }
    }

    @Test
    @DisplayName("Integración Tablero completo — bala vs tanque, bala vs bloque, bala vs base")
    void tableroColisionesIntegrado() {
        Tablero tablero = new Tablero();
        Reloj reloj   = new TableroTest.RelojFijo(System.nanoTime());

        TanqueEnemigo enemigo = new TanqueBasico(new Coordenada(300, 300));
        tablero.colocarEntidadEnCelda(enemigo);

        Bloque ladrillo = new BloqueLadrillo(new Coordenada(320, 300));
        tablero.colocarEntidadEnCelda(ladrillo);

        Base base = new Base(new Coordenada(340, 300));
        tablero.colocarEntidadEnCelda(base);

        Bala b1 = new Bala(new Coordenada(300, 300), Direccion.DERECHA, 1);
        tablero.colocarEntidadEnCelda(b1);
        tablero.actualizar(reloj);
        assertFalse(b1.estaActivo());
        assertFalse(enemigo.estaActivo());

        for (int i = 0; i < 3; i++) {
            Bala b = new Bala(new Coordenada(320, 300), Direccion.DERECHA, 1);
            tablero.colocarEntidadEnCelda(b);
            tablero.actualizar(reloj);
        }
        assertTrue(ladrillo.estaDestruido());

        Bala b2 = new Bala(new Coordenada(340, 300), Direccion.IZQUIERDA, 1);
        tablero.colocarEntidadEnCelda(b2);
        tablero.actualizar(reloj);
        assertTrue(base.estaDestruida());
    }
}