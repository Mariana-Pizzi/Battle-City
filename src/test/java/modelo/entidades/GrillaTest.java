package modelo.entidades;

import modelo.excepciones.CoordenadasFueraGrillaError;
import modelo.excepciones.NumeroInvalidoError;
import modelo.interfaces.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GrillaTest {
    private Grilla grilla;
    private final int COLS = 40;
    private final int FILAS = 30;
    private final int TAMANO = 20;

    static class EntidadPrueba implements Posicionable, Delimitable, Visitable {
        private final Coordenada coordenada;
        private final Tamano tamano;

        EntidadPrueba(double x, double y, int ancho, int alto) {
            this.coordenada = new Coordenada(x, y);
            this.tamano = new Tamano(ancho, alto);
        }

        @Override
        public Coordenada getCoordenada() {
            return coordenada;
        }

        @Override
        public Tamano getTamano() {
            return tamano;
        }

        @Override
        public void aceptar(Visitor visitor) {}

        @Override
        public Rect delimitar(){
            return new Rect(coordenada, tamano);
        }
    }

    @BeforeEach
    void setUp() {
        grilla = new Grilla();
    }

    @Nested
    class EntidadDentroDeLimites {
        @Test
        void testCrearEntidadDentroDeLimitesDebeDevolverTrue(){
            EntidadPrueba e = new EntidadPrueba(5, 5, 5, 5);
            assertTrue(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadTocandoBordeDerechoYInferiorDebeDevolverTrue() {
            int mapaAnchoPx = COLS * TAMANO;
            int mapaAltoPx  = FILAS * TAMANO;
            EntidadPrueba e = new EntidadPrueba(mapaAnchoPx - 4, mapaAltoPx - 4, 4, 4);
            assertTrue(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadQueSePasa1PixelPorLaDerechaDebeDevolverFalse() {
            int mapaAnchoPx = COLS * TAMANO;
            EntidadPrueba e = new EntidadPrueba(mapaAnchoPx - 4 + 1, 0, 4, 4);
            assertFalse(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadQueSePasa1PixelPorAbajoDebeDevolverFalse() {
            int mapaAltoPx = FILAS * TAMANO;
            EntidadPrueba e = new EntidadPrueba(0, mapaAltoPx - 4 + 1, 4, 4);
            assertFalse(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadConPosicionXNegativaDebeDevolverFalse() {
            EntidadPrueba e = new EntidadPrueba(-1, 0, 2, 2);
            assertFalse(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadConPosicionYNegativaDebeDevolverFalse() {
            EntidadPrueba e = new EntidadPrueba(0, -1, 2, 2);
            assertFalse(grilla.entidadDentroDeLimites(e));
        }
    }

    @Nested
    class ConversionCelda {
        @Test
        void testConversionCeldaEn00DebeDevolverCelda00() {
            Celda c = grilla.conversionCelda(0, 0);
            assertEquals(0, c.getFila());
            assertEquals(0, c.getColumna());
        }

        @Test
        void testConversionCeldaEnUltimoPixelValidoDebeDevolverUltimaCelda() {
            Celda c = grilla.conversionCelda(COLS * TAMANO - 1, FILAS * TAMANO - 1);
            assertEquals(FILAS - 1, c.getFila());
            assertEquals(COLS - 1, c.getColumna());
        }

        @Test
        void testConversionCeldaConNegativosDebeLanzarNumeroInvalidoError() {
            assertThrows(NumeroInvalidoError.class, () -> grilla.conversionCelda(-1, 0));
        }

        @Test
        void testConversionCeldaUnPixelFueraEnXDebeLanzarError() {
            assertThrows(CoordenadasFueraGrillaError.class, () -> grilla.conversionCelda(COLS * TAMANO, 0));
        }

        @Test
        void testConversionCeldaUnPixelFueraEnYDebeLanzarError() {
            assertThrows(CoordenadasFueraGrillaError.class, () -> grilla.conversionCelda(0, FILAS * TAMANO));
        }

    }
}