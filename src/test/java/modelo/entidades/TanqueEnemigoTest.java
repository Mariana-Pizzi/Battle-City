package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TanqueEnemigoTest {
    private Coordenada coordenada;
    private TanqueBasico basico;
    private TanqueBlindado blindado;
    private TanquePotente potente;
    private TanqueRapido rapido;

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(10, 10);
        basico = new TanqueBasico(coordenada);
        blindado = new TanqueBlindado(coordenada);
        potente = new TanquePotente(coordenada);
        rapido = new TanqueRapido(coordenada);
    }

    @Nested class EnemigoBasico {
        @Test
        void testTanqueBasicoMuereLuegoDe1Impacto() {
            assertTrue(basico.estaActivo());
            basico.recibirDano(1);
            assertFalse(basico.estaActivo());
        }

        @Test
        @DisplayName("Por defecto el tanque basico se mueve a 2px")
        void testTanqueBasicoSeMueveAVelocidadPorDefecto() {
            basico.cambiarDireccion(Direccion.ARRIBA);
            basico.mover();
            assertEquals(8, basico.getCoordenada().getY());
            basico.cambiarDireccion(Direccion.DERECHA);
            basico.mover();
            assertEquals(12, basico.getCoordenada().getX());
        }

        @Test
        @DisplayName("por defecto el cooldown es de 2000ms")
        void testTanqueBasicoTieneCooldownPorDefecto() {
            assertEquals(basico.cooldownDisparoMs, 2000L);
        }
    }

    @Nested class EnemigoBlindado {
        @Test
        void testTanqueBlindadoMuereLuegoDe3Impactos() {
            assertTrue(blindado.estaActivo());
            blindado.recibirDano(1);
            assertTrue(blindado.estaActivo());
            blindado.recibirDano(1);
            assertTrue(blindado.estaActivo());
            blindado.recibirDano(1);
            assertFalse(blindado.estaActivo());
        }

        @Test
        @DisplayName("Por defecto el tanque blindado se mueve a 2px")
        void testTanqueBlindadoSeMueveAVelocidadPorDefecto() {
            blindado.cambiarDireccion(Direccion.ARRIBA);
            blindado.mover();
            assertEquals(8, blindado.getCoordenada().getY());
            blindado.cambiarDireccion(Direccion.DERECHA);
            blindado.mover();
            assertEquals(12, blindado.getCoordenada().getX());
        }

        @Test
        @DisplayName("por defecto el cooldown es de 2000ms")
        void testTanqueBlindadoTieneCooldownPorDefecto() {
            assertEquals(blindado.cooldownDisparoMs, 2000L);
        }
    }

    @Nested class EnemigoPotente {
        @Test
        void testTanquePotenteMuereLuegoDe1Impacto() {
            assertTrue(potente.estaActivo());
            potente.recibirDano(1);
            assertFalse(potente.estaActivo());
        }

        @Test
        @DisplayName("Por defecto el tanque potente se mueve a 2px")
        void testTanquePotenteSeMueveAVelocidadPorDefecto() {
            potente.cambiarDireccion(Direccion.ARRIBA);
            potente.mover();
            assertEquals(8, potente.getCoordenada().getY());
            potente.cambiarDireccion(Direccion.DERECHA);
            potente.mover();
            assertEquals(12, potente.getCoordenada().getX());
        }

        @Test
        @DisplayName("el tanque potente dispara más rapido, cada 1seg")
        void testTanquePotenteTieneCooldownPorDefecto() {
            assertEquals(potente.cooldownDisparoMs, 1000L);
        }
    }

    @Nested class EnemigoRapido {
        @Test
        void testTanqueRapidoMuereLuegoDe1Impacto() {
            assertTrue(rapido.estaActivo());
            rapido.recibirDano(1);
            assertFalse(rapido.estaActivo());
        }

        @Test
        @DisplayName("Se mueve el doble de rapido que por defecto, 4")
        void testTanqueRapidoSeMueveAVelocidadPorDefecto() {
            rapido.cambiarDireccion(Direccion.ARRIBA);
            rapido.mover();
            assertEquals(6, rapido.getCoordenada().getY());
            rapido.cambiarDireccion(Direccion.DERECHA);
            rapido.mover();
            assertEquals(14, rapido.getCoordenada().getX());
        }

        @Test
        @DisplayName("por defecto el cooldown es de 2000ms")
        void testTanqueRapidoTieneCooldownPorDefecto() {
            assertEquals(rapido.cooldownDisparoMs, 2000L);
        }
    }
}