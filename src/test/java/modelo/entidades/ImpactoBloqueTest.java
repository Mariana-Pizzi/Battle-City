package modelo.entidades;

import modelo.entidades.Bloques.*;
import modelo.interfaces.BloqueFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ImpactoBloqueTest {
    private Coordenada coordenada;
    private Bala bala;
    private ConstructorDeBloques constructor;
    private BloqueFactory fabricaLadrillo;
    private BloqueFactory fabricaAcero;
    private BloqueFactory fabricaAgua;
    private BloqueFactory fabricaBosque;
    private Bloque ladrillo;

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(0, 0);
        bala = new Bala(coordenada, Direccion.ARRIBA, 1, OrigenBala.ENEMIGO);
        constructor = new ConstructorDeBloques();
        fabricaLadrillo = new BloqueLadrilloFactory();
        fabricaAcero = new BloqueAceroFactory();
        fabricaAgua = new BloqueAguaFactory();
        fabricaBosque = new BloqueBosqueFactory();
        ladrillo = constructor.crearBloque(coordenada, fabricaLadrillo);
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
        Bloque acero = constructor.crearBloque(coordenada, fabricaAcero);
        ImpactoBloque impacto = acero.reaccionarAlImpacto(bala);
        assertTrue(impacto.destruirBala);
        assertFalse(impacto.destruirBloque);
    }

    @Test
    @DisplayName("BloqueAgua: al impactar, no debe destruir ni bala ni bloque")
    void testBloqueAguaImpactaConBala() {
        Bloque agua = constructor.crearBloque(coordenada, fabricaAgua);
        ImpactoBloque impacto = agua.reaccionarAlImpacto(bala);
        assertFalse(impacto.destruirBala);
        assertFalse(impacto.destruirBloque);
    }

    @Test
    @DisplayName("BloqueBosque: al impactar, no debe destruir ni bala ni bloque")
    void testBloqueBosuqeImpactaConBala() {
        Bloque bosque = constructor.crearBloque(coordenada, fabricaBosque);
        ImpactoBloque impacto = bosque.reaccionarAlImpacto(bala);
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