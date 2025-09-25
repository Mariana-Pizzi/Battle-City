package modelo.entidades;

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
    private Coordenada coordenada;
    private TanqueJugador tanque;

    @BeforeEach
    void setUp() {
        colision = new Intersecciones();
        coordenada = new Coordenada(10, 10);
        bala1 = new Bala(coordenada,Direccion.DERECHA,1, OrigenBala.ENEMIGO);
        bala2 = new Bala(coordenada,Direccion.IZQUIERDA,1, OrigenBala.ENEMIGO);
        bala3 = new Bala(coordenada,Direccion.DERECHA,1, OrigenBala.ENEMIGO);
        tanque = new TanqueJugador(coordenada);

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
            BloqueAcero acero = new BloqueAcero(coordenada);
            colision.resolver(bala1, acero);
            assertFalse(bala1.estaActivo() || acero.estaDestruido());
        }

        @Test
        void testBalavsAguaNoDebeDestruirseNinguna() {
            BloqueAgua agua = new BloqueAgua(coordenada);
            colision.resolver(bala1, agua);
            assertTrue(bala1.estaActivo() && !agua.estaDestruido());
        }

        @Test
        void testBalaVsBosqueNoDebeDestruirseNinguna() {
            BloqueBosque bosque = new BloqueBosque(coordenada);
            colision.resolver(bala1, bosque);
            assertTrue(bala1.estaActivo() && !bosque.estaDestruido());
        }

        @Test
        @DisplayName("Ladrillo debe desactivarse luego del tercer impacto")
        void testBalaVsLadrillo() {
            BloqueLadrillo ladrillo = new BloqueLadrillo(coordenada);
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
            TanqueEnemigo basico = new TanqueBasico(coordenada);
            colision.resolver(bala1, basico);
            assertFalse(bala1.estaActivo());
            assertFalse(basico.estaActivo());
        }

        @Test
        @DisplayName("EnemigoBlindado debe desactivarse luego de 3 impactos")
        void testBalaVsTanqueEnemigoBlindado() {
            TanqueEnemigo blindado = new TanqueBlindado(coordenada);
            colision.resolver(bala1, blindado);
            assertFalse(bala1.estaActivo());
            assertTrue(blindado.estaActivo());

            colision.resolver(bala2, blindado);
            assertFalse(bala2.estaActivo());
            assertTrue(blindado.estaActivo());

            colision.resolver(bala3, blindado);
            assertFalse(bala3.estaActivo());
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
            Bloque acero = new BloqueAcero(coordenada);
            boolean permite_paso = colision.resolver(acero, tanque);
            assertFalse(permite_paso);
            assertTrue(tanque.estaActivo());
            assertFalse(acero.estaDestruido());
        }

        @Test
        @DisplayName("Bosque no bloquea paso de tanque, no se destruye ninguno")
        void testTanqueVsBosque() {
            Bloque bosque = new BloqueBosque(coordenada);
            boolean permite_paso = colision.resolver(bosque, tanque);
            assertTrue(permite_paso);
            assertTrue(tanque.estaActivo());
            assertFalse(bosque.estaDestruido());
        }

    }



}