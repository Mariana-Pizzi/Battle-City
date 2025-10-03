package modelo.entidades;

import modelo.excepciones.RelojNuloError;
import modelo.excepciones.TanqueNuloError;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import vistas.sprites.AspectoTanque;

import static org.junit.jupiter.api.Assertions.*;

class IAEstadoSimpleTest {

    static final class RelojControlable extends Reloj {
        private long ahoraNanos;

        RelojControlable(long inicioNanos) {
            this.ahoraNanos = inicioNanos;
        }

        void avanzarMs(long ms) {
            if (ms > 0) ms = ahoraNanos += ms * 1_000_000L;
        }

        @Override public double milisDesdeUltimoAvance() { return 0.0; }
        @Override public long tiempoActualNanos() { return ahoraNanos; }
    }

    private IAEstadoSimple ia;
    private RelojControlable reloj;


    @BeforeEach
    void setUp() {
        ia = new IAEstadoSimple();
        reloj = new RelojControlable(System.nanoTime());
    }

    private TanqueBridge enemigoCon(int vida, int vel, int fuerza, long cooldownMs) {
        ControlEnemigo control = new ControlEnemigo(new Movimiento(), new Disparo(cooldownMs), ia);
        return new TanqueBridge(new Coordenada(100, 100), vida, vel, fuerza, control, AspectoTanque.ENEMIGO_BLINDADO);
    }

    @Test
    @DisplayName("Valida argumentos: reloj nulo lanza RelojNuloError")
    void validaRelojNulo() {
        TanqueBridge enemigo = enemigoCon(1, 2, 1, 0);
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
        TanqueBridge enemigo = enemigoCon(1, /*vel*/2, /*fuerza*/1, /*cooldown*/0);

        double y0 = enemigo.getCoordenada().getY();

        enemigo.actualizar(reloj);                // preparaTick + IA → dispara 1
        Bala b1 = enemigo.consumirDisparoPendiente();
        assertNotNull(b1);
        b1.destruir();                            // liberar bala activa

        reloj.avanzarMs(2000);                    // si tu cooldown es 2000 ms
        enemigo.actualizar(reloj);                // dispara 2
        Bala b2 = enemigo.consumirDisparoPendiente();
        assertNotNull(b2);
    }
    /*

    @Test
    @DisplayName("Cambia de dirección cuando vence la ventana de conducta (forzando tiempo > 5s)")
    void cambiaDireccionAlVencerConducta() {
        TanqueBridge enemigo = enemigoCon(1, 2, 1, 0);
        ia.renovarComportamiento(enemigo, reloj);
        int callsAntes = enemigo.cambiarDireccionCalls;

        reloj.avanzarMs(10_000);
        ia.renovarComportamiento(enemigo, reloj);

        assertTrue(enemigo.cambiarDireccionCalls > callsAntes);
    }

    @Test
    @DisplayName("No resuelve atasco antes de 2s: sin moverse pero < 2s ⇒ no cambia dirección")
    void noResuelveAtascoAntesDe2s() {
        TanqueBridge enemigo = enemigoCon(1, 2, 1, 0);
        movimiento.setBloquearMovimiento(true);

        ia.renovarComportamiento(enemigo, reloj);
        int callsInicial = enemigo.cambiarDireccionCalls;

        reloj.avanzarMs(1_500);
        ia.renovarComportamiento(enemigo, reloj);

        assertEquals(callsInicial, enemigo.cambiarDireccionCalls,
                "No debe cambiar dirección si el atasco es menor a 2s.");
    }

    @Test
    @DisplayName("Resuelve atasco a los 2s: sin moverse por ≥ 2s ⇒ fuerza cambio de dirección")
    void resuelveAtascoALos2s() {
        movimiento.setBloquearMovimiento(true);

        ia.renovarComportamiento(enemigo, reloj);
        int callsInicial = enemigo.cambiarDireccionCalls;

        reloj.avanzarMs(2_000);
        ia.renovarComportamiento(enemigo, reloj);

        assertTrue(enemigo.cambiarDireccionCalls > callsInicial);
    }

    @Test
    @DisplayName("Si vuelve a moverse, el marcador de atasco se reinicia (no cambia dirección antes de 2s)")
    void siSeMueveReiniciaMarcador() {
        movimiento.setBloquearMovimiento(false);
        ia.renovarComportamiento(enemigo, reloj);
        int calls0 = enemigo.cambiarDireccionCalls;

        movimiento.setBloquearMovimiento(true);

        reloj.avanzarMs(1_500);
        ia.renovarComportamiento(enemigo, reloj);
        assertEquals(calls0, enemigo.cambiarDireccionCalls);

        reloj.avanzarMs(600);
        ia.renovarComportamiento(enemigo, reloj);
        assertTrue(enemigo.cambiarDireccionCalls > calls0);
    }

     */

}