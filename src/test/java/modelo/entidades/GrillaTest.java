package modelo.entidades;

import modelo.excepciones.CeldaFueraRangoError;
import modelo.excepciones.CoordenadasFueraGrillaError;
import modelo.excepciones.NumeroInvalidoError;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GrillaTest {
    private Grilla grilla;
    private int COLS = 4;
    private int FILAS = 3;
    private int TAMANO = 16;


    static class EntidadPrueba implements Entidad {
        private Coordenada coordenada;
        private Tamano tamano;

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
    }

    @BeforeEach
    void setUp() {
        grilla = new Grilla(COLS, FILAS, TAMANO);
    }

    @Nested
    class ValoresNegativos {
        @Test
        void testCrearConColumnasNegativoDebeLanzarError(){
            assertThrows(NumeroInvalidoError.class, () -> new Grilla(-40, 20, 400));
        }

        @Test
        void testCrearConFilasNegativoDebeLanzarError(){
            assertThrows(NumeroInvalidoError.class, () -> new Grilla(40, -20, 400));
        }

        @Test
        void testCrearConTamanoNegativoDebeLanzarError(){
            assertThrows(NumeroInvalidoError.class, () -> new Grilla(40, 20, -400));
        }
    }

    @Nested
    class EntidadDentroDeLimites {
        @Test
        void testCrearEntidadDentroDeLimitesDebeDevolverTrue(){
            Entidad e = new EntidadPrueba(5, 5, 5, 5);
            assertTrue(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadTocandoBordeDerechoYInferiorDebeDevolverTrue() {
            int mapaAnchoPx = COLS * TAMANO;
            int mapaAltoPx  = FILAS * TAMANO;
            Entidad e = new EntidadPrueba(mapaAnchoPx - 4, mapaAltoPx - 4, 4, 4);
            assertTrue(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadQueSePasa1PixelPorLaDerechaDebeDevolverFalse() {
            int mapaAnchoPx = COLS * TAMANO;
            Entidad e = new EntidadPrueba(mapaAnchoPx - 4 + 1, 0, 4, 4);
            assertFalse(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadQueSePasa1PixelPorAbajoDebeDevolverFalse() {
            int mapaAltoPx = FILAS * TAMANO;
            Entidad e = new EntidadPrueba(0, mapaAltoPx - 4 + 1, 4, 4);
            assertFalse(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadConPosicionXNegativaDebeDevolverFalse() {
            Entidad e = new EntidadPrueba(-1, 0, 2, 2);
            assertFalse(grilla.entidadDentroDeLimites(e));
        }

        @Test
        void testEntidadConPosicionYNegativaDebeDevolverFalse() {
            Entidad e = new EntidadPrueba(0, -1, 2, 2);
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

    @Nested
    class CeldaDentroDeLimite {
        @Test
        void testCeldaDentroLimiteDebeSerTrueEnBordesValidos() {
            assertTrue(grilla.celdaDentroLimite(new Celda(0, 0)));
        }

        @Test
        void testCeldaBordeDentroLimiteDebeSerTrueEnBordesValidos() {
            assertTrue(grilla.celdaDentroLimite(new Celda(FILAS - 1, COLS - 1)));
        }

        @Test
        void testCeldaFueraPorDerechaDebeSerFalse() {
            assertFalse(grilla.celdaDentroLimite(new Celda(0, COLS)));
        }

        @Test
        void testCeldaFueraPorAbajoDebeSerFalse() {
            assertFalse(grilla.celdaDentroLimite(new Celda(FILAS, 0)));
        }
    }

    @Nested
    class DentroDeLimitesIndices {
        @Test
        void testDentroLimiteDebeSerTrue() {
            assertTrue(grilla.dentroDeLimites(0, 0));
        }

        @Test
        void testBordeDentroLimiteDebeSerTrue() {
            assertTrue(grilla.dentroDeLimites(FILAS - 1, COLS - 1));
        }

        @Test
        void testFilaNegativaDebeSerFalse() {
            assertFalse(grilla.dentroDeLimites(-1, 0));
        }

        @Test
        void testColumnaNegativaDebeSerFalse() {
            assertFalse(grilla.dentroDeLimites(1, -2));
        }

        @Test
        void testLimiteSePasaPorAbajoDebeSerFalse() {
            assertFalse(grilla.dentroDeLimites(FILAS, 0));
        }

        @Test
        void testLimiteSePasaPorDerechaDebeSerFalse() {
            assertFalse(grilla.dentroDeLimites(0, COLS));
        }
    }
}