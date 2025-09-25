package modelo.entidades;

import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.Colocable;
import modelo.interfaces.Entidad;
import modelo.interfaces.Visitor;

import java.util.Random;
import java.util.function.Supplier;

public class Spawn implements Entidad, Colocable {
    private static final long DURACION_MS = 60_000_000_000L; // 60s = 1m
    private static final int  LIMITE_TOTAL = 10;

    private Random random;
    private int totalPendientes;
    private int generadoTotal;
    private long ventanaInicioNanos;

    public static final Tamano TAMANO = new Tamano(20,20);
    private Coordenada coordenada;
    private Tamano tamano;

    public Spawn() {
        this.coordenada = new Coordenada(0,0);
        this.tamano = TAMANO;
        this.ventanaInicioNanos = 0L;
        this.random = new Random();
        this.totalPendientes = LIMITE_TOTAL;
    }

    public Spawn(int totalPendientes) {
        this.coordenada = new Coordenada(0,0);
        this.tamano = TAMANO;
        this.ventanaInicioNanos = 0L;
        this.random = new Random();
        if(totalPendientes > LIMITE_TOTAL) {
            this.totalPendientes = LIMITE_TOTAL;
        } else {
            this.totalPendientes = totalPendientes;
        }
    }

    public boolean tienePendientes() {
        return generadoTotal < totalPendientes;
    }

    public boolean ventanaActiva(long ahora) {
        if (ventanaInicioNanos == 0L) {
            ventanaInicioNanos = ahora;
            return true;
        }
        return (ahora - ventanaInicioNanos) <= DURACION_MS;
    }

    private Supplier<TanqueEnemigo> elegirEnemigo(Coordenada spawnCoord) {
        int pick = random.nextInt(4);
        return switch (pick) {
            case 0 -> () -> new TanqueBasico(new Coordenada(spawnCoord.getX(), spawnCoord.getY()));
            case 1 -> () -> new TanqueRapido(new Coordenada(spawnCoord.getX(), spawnCoord.getY()));
            case 2 -> () -> new TanquePotente(new Coordenada(spawnCoord.getX(), spawnCoord.getY()));
            default -> () -> new TanqueBlindado(new Coordenada(spawnCoord.getX(), spawnCoord.getY()));
        };
    }

    private Coordenada coordEnBordeSuperior() {
        int anchoMapa = 800;
        int anchoTanque = Tanque.TAMANO.getAncho();
        int borde = anchoMapa - anchoTanque;
        int x = random.nextInt(borde + 1);
        int y = 0;
        return new Coordenada(x, y);
    }

    public void tick(Reloj reloj, Tablero tablero) {
        long ahora = reloj.tiempoActualNanos();
        if(ventanaActiva(ahora) && generadoTotal < totalPendientes && tienePendientes()) {
            Coordenada coord = coordEnBordeSuperior();
            Supplier<TanqueEnemigo> enemigo = elegirEnemigo(coord);
            TanqueEnemigo tanque = enemigo.get();

            tablero.colocar(tanque);
            generadoTotal++;
        }
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {
        return tamano;
    }

    @Override
    public Rect delimitador() {
        return new Rect(coordenada, tamano);
    }

    @Override
    public void aceptar(Visitor visitor) {
        if (visitor == null){
            throw new VisitorNuloError();
        }
        visitor.visitarSpawn(this);
    }

    @Override
    public void colocarEn(Tablero tablero) {
        aceptar(tablero);
    }

}
