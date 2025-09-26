package modelo.entidades;

import modelo.interfaces.BloqueFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BloqueTest {
    private Coordenada coordenada;
    private Tanque tanque;
    private Bala bala;
    private ConstructorDeBloques constructor;
    private BloqueFactory fabricaLadrillo;
    private BloqueFactory fabricaAcero;
    private BloqueFactory fabricaAgua;
    private BloqueFactory fabricaBosque;
    private Bloque ladrillo;
    private Bloque acero;
    private Bloque agua;
    private Bloque bosque;

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(10, 20);
        tanque = new TanqueTest.TanquePrueba(coordenada, 1);
        bala = new Bala(coordenada, Direccion.ARRIBA, 1, OrigenBala.ENEMIGO);
        constructor = new ConstructorDeBloques();
        fabricaLadrillo = new BloqueLadrilloFactory();
        fabricaAcero = new BloqueAceroFactory();
        fabricaAgua = new BloqueAguaFactory();
        fabricaBosque = new BloqueBosqueFactory();
        ladrillo = constructor.crearBloque(coordenada, fabricaLadrillo);
        acero = constructor.crearBloque(coordenada, fabricaAcero);
        agua = constructor.crearBloque(coordenada, fabricaAgua);
        bosque = constructor.crearBloque(coordenada, fabricaBosque);
    }

    @Test
    void testAguaBloqueaPasoATanque() {
        assertFalse(agua.permitePasoDe(tanque));
    }

    @Test
    void testAguaDejaPasaABala() {
        assertTrue(agua.permitePasoDe(bala));
    }

    @Test
    void testBosqueDejaPasaABala() {
        assertTrue(bosque.permitePasoDe(bala));
    }

    @Test
    void testBosqueDejaPasaATanque() {
        assertTrue(bosque.permitePasoDe(tanque));
    }

    @Test
    void testAceroBloqueaPasoATanque() {
        assertFalse(acero.permitePasoDe(tanque));
    }

    @Test
    void testAceroBloqueaPasoABala() {
        assertFalse(acero.permitePasoDe(bala));
    }

    @Test
    void testLadrilloBloqueaPasoATanque() {
        assertFalse(ladrillo.permitePasoDe(tanque));
    }

}