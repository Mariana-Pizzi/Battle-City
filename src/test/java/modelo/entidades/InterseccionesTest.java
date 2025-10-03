package modelo.entidades;

import modelo.entidades.Bloques.*;
import modelo.entidades.Tanques.TanqueBasicoFactory;
import modelo.entidades.Tanques.TanqueBlindadoFactory;
import modelo.entidades.Tanques.TanqueJugadorFactory;
import modelo.interfaces.BloqueFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterseccionesTest {
    private Intersecciones colision;
    private Bala bala1;
    private Bala bala2;
    private Bala bala3;
    private Bala balaE1;
    private Bala balaE2;
    private Bala balaE3;
    private Coordenada coordenada;
    private TanqueBridge tanque;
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
        colision = new Intersecciones();
        coordenada = new Coordenada(10, 10);

        bala1 = new Bala(coordenada,Direccion.DERECHA,1, OrigenBala.ENEMIGO);
        bala2 = new Bala(coordenada,Direccion.IZQUIERDA,1, OrigenBala.ENEMIGO);
        bala3 = new Bala(coordenada,Direccion.DERECHA,1, OrigenBala.ENEMIGO);

        balaE1 = new Bala(coordenada,Direccion.DERECHA,1, OrigenBala.JUGADOR);
        balaE2 = new Bala(coordenada,Direccion.DERECHA,1, OrigenBala.JUGADOR);
        balaE3 = new Bala(coordenada,Direccion.DERECHA,1, OrigenBala.JUGADOR);

        tanque = new TanqueJugadorFactory().crear(coordenada);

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

    @Nested class BalaVsBala {
        @Test
        void testBalaIntersectaConOtraBalaDevuelveTrue() {
            assertTrue(colision.intersecta(bala1, bala2));
        }

        @Test
        void testBalaColisionaConOtraBalaDebenDestruirseAmbas() {
            colision.resolver(bala1, bala2);
            assertFalse(bala1.estaActivo() || bala2.estaActivo());
        }
    }

    @Nested class BalaVsBloque {
        @Test
        void testBalaVsAceroDebeDestruirBalaConservarBloque() {
            colision.resolver(bala1, acero);
            assertFalse(bala1.estaActivo() || acero.estaDestruido());
        }

        @Test
        void testBalavsAguaNoDebeDestruirseNinguna() {
            colision.resolver(bala1, agua);
            assertTrue(bala1.estaActivo() && !agua.estaDestruido());
        }

        @Test
        void testBalaVsBosqueNoDebeDestruirseNinguna() {
            colision.resolver(bala1, bosque);
            assertTrue(bala1.estaActivo() && !bosque.estaDestruido());
        }

        @Test
        @DisplayName("Ladrillo debe desactivarse luego del tercer impacto")
        void testBalaVsLadrillo() {
            colision.resolver(bala1, ladrillo);
            assertFalse(bala1.estaActivo());
            assertFalse(ladrillo.estaDestruido());

            colision.resolver(bala2, ladrillo);
            assertFalse(bala2.estaActivo());
            assertFalse(ladrillo.estaDestruido());

            colision.resolver(bala3, ladrillo);
            assertFalse(bala3.estaActivo());
            assertTrue(ladrillo.estaDestruido());
        }

    }

    @Nested class BalaVsTanque {
        @Test
        @DisplayName("TanqueJugador debe desactivarse luego del tercer impacto")
        void testBalaVsTanqueJugador() {
            colision.resolver(bala1, tanque);
            assertFalse(bala1.estaActivo());
            assertTrue(tanque.estaActivo());

            colision.resolver(bala2, tanque);
            assertFalse(bala2.estaActivo());
            assertTrue(tanque.estaActivo());

            colision.resolver(bala3, tanque);
            assertFalse(bala3.estaActivo());
            assertFalse(tanque.estaActivo());
        }

        @Test
        @DisplayName("EnemigoBasico debe desactivarse luego de 1 impacto")
        void testBalaVsTanqueEnemigoBasico() {
            TanqueBridge basico = new TanqueBasicoFactory().crear(coordenada);
            colision.resolver(balaE1, basico);
            assertFalse(balaE1.estaActivo());
            assertFalse(basico.estaActivo());
        }

        @Test
        @DisplayName("EnemigoBlindado debe desactivarse luego de 3 impactos")
        void testBalaVsTanqueEnemigoBlindado() {
            TanqueBridge blindado = new TanqueBlindadoFactory().crear(coordenada);
            colision.resolver(balaE1, blindado);
            assertFalse(balaE1.estaActivo());
            assertTrue(blindado.estaActivo());

            colision.resolver(balaE2, blindado);
            assertFalse(balaE2.estaActivo());
            assertTrue(blindado.estaActivo());

            colision.resolver(balaE3, blindado);
            assertFalse(balaE3.estaActivo());
            assertFalse(blindado.estaActivo());
        }
    }

    @Nested class BalaVsBase {
        @Test
        @DisplayName("Base debe destruirse luego de 1 impacto")
        void testBalaVsBase() {
            Base base = new Base(coordenada);
            colision.resolver(bala1, base);
            assertFalse(bala1.estaActivo());
            assertTrue(base.estaDestruida());
        }
    }

    @Nested class TanqueVsBloque {
        @Test
        @DisplayName("Acero bloquea paso de tanque, no se destruye ninguno")
        void testTanqueVsAcero() {
            boolean permite_paso = colision.resolver(acero, tanque);
            assertFalse(permite_paso);
            assertTrue(tanque.estaActivo());
            assertFalse(acero.estaDestruido());
        }

        @Test
        @DisplayName("Bosque no bloquea paso de tanque, no se destruye ninguno")
        void testTanqueVsBosque() {
            boolean permite_paso = colision.resolver(bosque, tanque);
            assertTrue(permite_paso);
            assertTrue(tanque.estaActivo());
            assertFalse(bosque.estaDestruido());
        }

    }



}