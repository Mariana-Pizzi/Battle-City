package modelo.entidades;

import modelo.excepciones.RelojNuloError;
import modelo.excepciones.TanqueNuloError;
import modelo.interfaces.ComportamientoIA;
import modelo.interfaces.Visitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IAEstadoSimpleTest {
    static final class RelojControlable extends Reloj {
        private long ahoraNanos;
        private double ultimoDeltaMs;

        RelojControlable(long inicioNanos) {
            this.ahoraNanos = inicioNanos;
            this.ultimoDeltaMs = 0.0;
        }

        void avanzarMs(long ms) {
            if (ms < 0) ms = 0;
            this.ahoraNanos += ms * 1_000_000L;
            this.ultimoDeltaMs = ms;
        }

        @Override public double milisDesdeUltimoAvance() { return ultimoDeltaMs; }
        @Override public long tiempoActualNanos() { return ahoraNanos; }
    }

    static final class EnemigoTest extends TanqueEnemigo {
        private boolean bloquearMovimiento = false;
        int cambiarDireccionCalls = 0;

        EnemigoTest(Coordenada c, ComportamientoIA ia) {
            super(c, 1, ia);
        }

        void setBloquearMovimiento(boolean b) { this.bloquearMovimiento = b; }

        @Override
        public void mover() {
            if (!bloquearMovimiento) {
                super.mover();
            }
            // si está bloqueado, no modifica coordenadas (simula atasco)
        }

        @Override
        public void cambiarDireccion(Direccion direccion) {
            super.cambiarDireccion(direccion);
            cambiarDireccionCalls++;
        }

        @Override
        public void aceptar(Visitor visitor) {}
    }

    private IAEstadoSimple ia;
    private RelojControlable reloj;
    private EnemigoTest enemigo;

    @BeforeEach
    void setUp() {
        ia = new IAEstadoSimple();
        reloj = new RelojControlable(1_000_000_000L);
        enemigo = new EnemigoTest(new Coordenada(100, 100), ia);
    }

    @Test
    @DisplayName("Valida argumentos: reloj nulo lanza RelojNuloError")
    void validaRelojNulo() {
        assertThrows(RelojNuloError.class, () -> ia.renovarComportamiento(enemigo, null));
    }

    @Test
    @DisplayName("Valida argumentos: enemigo nulo lanza TanqueNuloError")
    void validaTanqueNulo() {
        assertThrows(TanqueNuloError.class, () -> ia.renovarComportamiento(null, reloj));
    }

    @Test
    @DisplayName("En cada tick: mueve y dispara (disparo pendiente no nulo)")
    void mueveYDisparaCadaTick() {
        double y0 = enemigo.getCoordenada().getY();

        ia.renovarComportamiento(enemigo, reloj);
        assertTrue(enemigo.getCoordenada().getY() < y0);
        Bala b1 = enemigo.consumirDisparoPendiente();
        assertNotNull(b1);

        b1.destruir();
        reloj.avanzarMs(100);
        ia.renovarComportamiento(enemigo, reloj);
        Bala b2 = enemigo.consumirDisparoPendiente();
        assertNotNull(b2);
    }

    @Test
    @DisplayName("Cambia de dirección cuando vence la ventana de conducta (forzando tiempo > 5s)")
    void cambiaDireccionAlVencerConducta() {

        ia.renovarComportamiento(enemigo, reloj);
        int callsAntes = enemigo.cambiarDireccionCalls;

        reloj.avanzarMs(10_000);
        ia.renovarComportamiento(enemigo, reloj);

        assertTrue(enemigo.cambiarDireccionCalls > callsAntes);
    }

    @Test
    @DisplayName("No resuelve atasco antes de 2s: sin moverse pero < 2s ⇒ no cambia dirección")
    void noResuelveAtascoAntesDe2s() {
        // Bloquear movimiento para simular atasco
        enemigo.setBloquearMovimiento(true);

        // Tick inicial: fija ultimaPos y timers
        ia.renovarComportamiento(enemigo, reloj);
        int callsInicial = enemigo.cambiarDireccionCalls;

        // Avanzo 1500 ms (< 2s), sigue atascado pero no debe cambiar
        reloj.avanzarMs(1_500);
        ia.renovarComportamiento(enemigo, reloj);

        assertEquals(callsInicial, enemigo.cambiarDireccionCalls,
                "No debe cambiar dirección si el atasco es menor a 2s.");
    }

    @Test
    @DisplayName("Resuelve atasco a los 2s: sin moverse por ≥ 2s ⇒ fuerza cambio de dirección")
    void resuelveAtascoALos2s() {
        enemigo.setBloquearMovimiento(true);

        ia.renovarComportamiento(enemigo, reloj);
        int callsInicial = enemigo.cambiarDireccionCalls;

        reloj.avanzarMs(2_000);
        ia.renovarComportamiento(enemigo, reloj);

        assertTrue(enemigo.cambiarDireccionCalls > callsInicial);
    }

    @Test
    @DisplayName("Si vuelve a moverse, el marcador de atasco se reinicia (no cambia dirección antes de 2s)")
    void siSeMueveReiniciaMarcador() {
        enemigo.setBloquearMovimiento(false);
        ia.renovarComportamiento(enemigo, reloj);
        int calls0 = enemigo.cambiarDireccionCalls;

        enemigo.setBloquearMovimiento(true);

        reloj.avanzarMs(1_500);
        ia.renovarComportamiento(enemigo, reloj);
        assertEquals(calls0, enemigo.cambiarDireccionCalls);

        reloj.avanzarMs(600);
        ia.renovarComportamiento(enemigo, reloj);
        assertTrue(enemigo.cambiarDireccionCalls > calls0);
    }

}