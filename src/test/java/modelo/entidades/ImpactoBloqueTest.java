package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ImpactoBloqueTest {
    private Coordenada coordenada;
    private Bala bala;
    private BloqueLadrillo ladrillo;

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(0, 0);
        bala = new Bala(coordenada, Direccion.ARRIBA, 1, OrigenBala.ENEMIGO);
        ladrillo = new BloqueLadrillo(coordenada);
    }

    @Test
    void testImpactoBloqueDebeReflejarFlagsDelConstructor() {
        ImpactoBloque ib = new ImpactoBloque(true, false);
        assertTrue(ib.destruirBala);
        assertFalse(ib.destruirBloque);
    }

    @Test
    @DisplayName("BloqueAcero: al impactar, debe destruir la bala y conservar el bloque")
    void testBloqueAceroImpactaConBala() {
        BloqueAcero acero = new BloqueAcero(coordenada);
        ImpactoBloque impacto = acero.reaccionarAlImpacto(bala);
        assertTrue(impacto.destruirBala);
        assertFalse(impacto.destruirBloque);
    }

    @Test
    @DisplayName("BloqueAgua: al impactar, no debe destruir ni bala ni bloque")
    void testBloqueAguaImpactaConBala() {
        BloqueAgua agua = new BloqueAgua(coordenada);
        ImpactoBloque impacto = agua.reaccionarAlImpacto(bala);
        assertFalse(impacto.destruirBala);
        assertFalse(impacto.destruirBloque);
    }


    @Nested
    class BloqueDeLAdrilloImpactoConBala {
        @Test
        @DisplayName("BloqueLadrillo: no debe destruirse con un impacto")
        void testBloqueLadrilloImpactoCon1Bala() {
            ImpactoBloque impacto1 = ladrillo.reaccionarAlImpacto(bala);
            assertTrue(impacto1.destruirBala);
            assertFalse(impacto1.destruirBloque);
        }

        @DisplayName("BloqueLadrillo: no debe destruirse con dos impactos")
        @Test
        void testBloqueLadrilloImpactoCon2Balas() {
            ladrillo.reaccionarAlImpacto(bala);
            ImpactoBloque impacto2 = ladrillo.reaccionarAlImpacto(bala);
            assertTrue(impacto2.destruirBala);
            assertFalse(impacto2.destruirBloque);
        }

        @DisplayName("BloqueLadrillo: debe destruirse con tres impactos")
        @Test
        void testBloqueLadrilloImpactoCon3Balas() {
            ladrillo.reaccionarAlImpacto(bala);
            ladrillo.reaccionarAlImpacto(bala);
            ImpactoBloque impacto3 = ladrillo.reaccionarAlImpacto(bala);
            assertTrue(impacto3.destruirBala);
            assertTrue(impacto3.destruirBloque);
        }
    }
}