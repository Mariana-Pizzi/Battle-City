package modelo.entidades;

import modelo.excepciones.RelojNuloError;
import modelo.excepciones.TanqueNuloError;
import modelo.interfaces.ComportamientoIA;

import java.util.Random;

public class IAEstadoSimple implements ComportamientoIA {
    private static final long ATASCO_MAX_NS = 2_000_000_000L; //2s

    private Random numeroAleatorio;
    private long proximoCambioConducta;
    private long ultimoChequeoAtasco;
    private Coordenada ultimaPos;

    public IAEstadoSimple() {
        this.numeroAleatorio = new Random();
        this.proximoCambioConducta = 0;
        this.ultimoChequeoAtasco = 0;
        this.ultimaPos = null;
    }

    private Direccion siguienteDireccionAleatoria() {
        return switch (numeroAleatorio.nextInt(4)) {
            case 0 -> Direccion.ARRIBA;
            case 1 -> Direccion.ABAJO;
            case 2 -> Direccion.IZQUIERDA;
            default -> Direccion.DERECHA;
        };
    }

    private long sortearTiempoConducta() {
        long ms = 1_000L + numeroAleatorio.nextInt(4_000);
        return ms * 1_000_000L;
    }

    private void validarArgumentos(TanqueBridge enemigo, Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        if(enemigo == null) {
            throw new TanqueNuloError();
        }
    }

    private void inicializarPosicion(TanqueBridge enemigo, long ahora) {
        if (ultimaPos == null) {
            ultimaPos = enemigo.getCoordenada();
            enemigo.cambiarDireccion(siguienteDireccionAleatoria());
            ultimoChequeoAtasco = ahora;
            proximoCambioConducta = ahora + sortearTiempoConducta();
        }
    }

    private void procesarCambioConducta(TanqueBridge enemigo, long ahora) {
        if(ahora >= proximoCambioConducta) {
            enemigo.cambiarDireccion(siguienteDireccionAleatoria());
            proximoCambioConducta = ahora + sortearTiempoConducta();
        }
    }

    private boolean seMovio(TanqueBridge enemigo) {
        return !enemigo.getCoordenada().estaEnMismoLugar(ultimaPos);
    }

    private void actualizarMarcadorDeMovimiento(TanqueBridge enemigo, long ahora) {
        ultimoChequeoAtasco = ahora;
        ultimaPos = enemigo.getCoordenada();
    }

    private void resolverAtasco(TanqueBridge enemigo, long ahora) {
        if (!seMovio(enemigo) && (ahora - ultimoChequeoAtasco) >= ATASCO_MAX_NS) {
            enemigo.cambiarDireccion(siguienteDireccionAleatoria());
            actualizarMarcadorDeMovimiento(enemigo, ahora);
        } else if (seMovio(enemigo)) {
            actualizarMarcadorDeMovimiento(enemigo, ahora);
        }
    }

    @Override
    public void renovarComportamiento(TanqueBridge enemigo, Reloj reloj) {
        validarArgumentos(enemigo, reloj);

        long ahora = reloj.tiempoActualNanos();

        inicializarPosicion(enemigo, ahora);
        procesarCambioConducta(enemigo, ahora);

        enemigo.mover();
        enemigo.disparar();

        resolverAtasco(enemigo, ahora);

    }
}
