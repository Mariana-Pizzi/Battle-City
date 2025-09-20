package modelo.entidades;

import modelo.excepciones.RelojNuloError;
import modelo.excepciones.TableroNuloError;
import modelo.interfaces.Entidad;
import modelo.interfaces.RegistroTablero;

import java.util.Random;

public abstract class TanqueEnemigo extends Tanque implements Entidad {
    public static final long ATASCO_MAX_NANOS = 2_000_000_000L; // 2s
    private static final double EPS_ATASCO = 0.5;

    private Random numeroAleatorio;
    private long proximoCambioDireccionNanos;
    private long ultimoChequeoNanos;
    private Coordenada ultimaPos;
    protected long cooldownDisparoMs;
    private long ultimoDisparoNanos;

    public TanqueEnemigo(Coordenada coordenada, int vida) {
        super(coordenada, vida);
        this.ultimaPos = coordenada;
        this.numeroAleatorio = new Random();
        this.proximoCambioDireccionNanos = 0L;
        this.ultimoChequeoNanos = 0L;
        this.cooldownDisparoMs = 2000;
        this.ultimoDisparoNanos = 0L;
    }

    private Direccion direccionAleatoria() {
        return switch (numeroAleatorio.nextInt(4)) {
            case 0 -> Direccion.ARRIBA;
            case 1 -> Direccion.ABAJO;
            case 2 -> Direccion.IZQUIERDA;
            default -> Direccion.DERECHA;
        };
    }

    //deberia haber una clase IA aparte¿?
    public void actualizarIa(Reloj reloj, Tablero tablero) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        if (tablero == null) {
            throw new TableroNuloError();
        }
        long ahora = reloj.tiempoActualNanos();

        if (proximoCambioDireccionNanos == 0L || ahora >= proximoCambioDireccionNanos) {
            cambiarDireccion(direccionAleatoria());
            long nuevoTiempoConducta = 1_000L + numeroAleatorio.nextInt(4_000);
            proximoCambioDireccionNanos = ahora + nuevoTiempoConducta * 1_000_000L;
        }

        mover();

        if (puedeDisparar() && (ahora - ultimoDisparoNanos) >= cooldownDisparoMs) {
            disparar();
            if(balaActiva != null && balaActiva.estaActivo()) {
                tablero.colocarEntidadEnCelda(balaActiva);
            }
            ultimoDisparoNanos = ahora;
        }

        //esto deberia hacerlo la clase coorde¿?
        double dx = Math.abs(getCoordenada().getX() - ultimaPos.getX());
        double dy = Math.abs(getCoordenada().getY() - ultimaPos.getY());
        boolean casiSinMoviimento = (dx + dy) < EPS_ATASCO;

        if (ultimoChequeoNanos == 0L) {
            ultimoChequeoNanos = ahora;
            ultimaPos = new Coordenada(getCoordenada().getX(), getCoordenada().getY());
        } else if (casiSinMoviimento && (ahora - ultimoChequeoNanos) >= ATASCO_MAX_NANOS) {
            cambiarDireccion(direccionAleatoria());
            ultimoChequeoNanos = ahora;
            ultimaPos = new Coordenada(getCoordenada().getX(), getCoordenada().getY());
        } else if (!casiSinMoviimento) {
            ultimoChequeoNanos = ahora;
            ultimaPos = new Coordenada(getCoordenada().getX(), getCoordenada().getY());
        }

    }

    protected void setCooldownDisparoMs(long ms) { this.cooldownDisparoMs = Math.max(0, ms); }
    protected void setVelocidadPxPorFrame(int px) { this.velocidadPx = px; }

    @Override
    public void aceptar(RegistroTablero registro) {
        registro.registrar(this);
    }
}
