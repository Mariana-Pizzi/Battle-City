package modelo.entidades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TanqueEnemigoTest {
    private Coordenada coordenada;
    private TanqueBridge basico;
    private TanqueBridge blindado;
    private TanqueBridge potente;
    private TanqueBridge rapido;

    static final class RelojControlable extends Reloj {
        private long now;
        RelojControlable(long startNanos) { this.now = startNanos; }
        void avanzarMs(long ms) { now += ms * 1_000_000L; }
        @Override public long tiempoActualNanos() { return now; }
        @Override public double milisDesdeUltimoAvance() { return 0.0; }
    }

    @BeforeEach
    void setUp() {
        coordenada = new Coordenada(10, 10);
        basico = new TanqueBasicoFactory().crear(coordenada);
        blindado = new TanqueBlindadoFactory().crear(coordenada);
        potente = new TanquePotenteFactory().crear(coordenada);
        rapido = new TanqueRapidoFactory().crear(coordenada);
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
            RelojControlable reloj = new RelojControlable(System.nanoTime());

            basico.actualizar(reloj); //Primer Tick, la ia dispara
            Bala b1 = basico.consumirDisparoPendiente();
            assertNotNull(b1);
            b1.destruir();

            reloj.avanzarMs(1999);
            basico.actualizar(reloj);
            assertNull(basico.consumirDisparoPendiente()); //todavia esta dentro de colldown, no dispara

            reloj.avanzarMs(1);
            basico.actualizar(reloj);
            Bala b2 = basico.consumirDisparoPendiente();
            assertNotNull(b2); //ya paso cooldown puede disparar
            b2.destruir();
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
            RelojControlable reloj = new RelojControlable(System.nanoTime());

            blindado.actualizar(reloj); //Primer Tick, la ia dispara
            Bala b1 = blindado.consumirDisparoPendiente();
            assertNotNull(b1);
            b1.destruir();

            reloj.avanzarMs(1999);
            blindado.actualizar(reloj);
            assertNull(blindado.consumirDisparoPendiente()); //todavia esta dentro de colldown, no dispara

            reloj.avanzarMs(1);
            blindado.actualizar(reloj);
            Bala b2 = blindado.consumirDisparoPendiente();
            assertNotNull(b2); //ya paso cooldown puede disparar
            b2.destruir();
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
            RelojControlable reloj = new RelojControlable(System.nanoTime());

            potente.actualizar(reloj); //Primer Tick, la ia dispara
            Bala b1 = potente.consumirDisparoPendiente();
            assertNotNull(b1);
            b1.destruir();

            reloj.avanzarMs(999);
            potente.actualizar(reloj);
            assertNull(potente.consumirDisparoPendiente()); //todavia esta dentro de colldown, no dispara

            reloj.avanzarMs(1);
            potente.actualizar(reloj);
            Bala b2 = potente.consumirDisparoPendiente();
            assertNotNull(b2); //ya paso cooldown puede disparar
            b2.destruir();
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
            RelojControlable reloj = new RelojControlable(System.nanoTime());

            basico.actualizar(reloj); //Primer Tick, la ia dispara
            Bala b1 = basico.consumirDisparoPendiente();
            assertNotNull(b1);
            b1.destruir();

            reloj.avanzarMs(1999);
            basico.actualizar(reloj);
            assertNull(basico.consumirDisparoPendiente()); //todavia esta dentro de colldown, no dispara

            reloj.avanzarMs(1);
            basico.actualizar(reloj);
            Bala b2 = basico.consumirDisparoPendiente();
            assertNotNull(b2); //ya paso cooldown puede disparar
            b2.destruir();
        }
    }
}