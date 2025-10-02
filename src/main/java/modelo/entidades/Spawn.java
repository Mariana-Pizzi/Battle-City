package modelo.entidades;

import modelo.entidades.Tanques.TanqueBasicoFactory;
import modelo.entidades.Tanques.TanqueBlindadoFactory;
import modelo.entidades.Tanques.TanquePotenteFactory;
import modelo.entidades.Tanques.TanqueRapidoFactory;
import modelo.excepciones.VisitorNuloError;
import modelo.interfaces.*;

import java.util.Random;
import java.util.List;
import java.util.function.Supplier;

public class Spawn implements Colocable, Posicionable, Delimitable, Visitable {
    private static final long DURACION_MS = 60_000_000_000L; // 60s = 1m
    private static final int  LIMITE_TOTAL = 5;
    private static final int  MIN_INTERVALO_SPAWN_MS = 1_000;
    private static final int  MAX_INTERVALO_SPAWN_MS = 5_000;
    public static final Tamano TAMANO = new Tamano(20,20);

    private Random random;
    private List<TanqueFactory> fabricasEnemigos;
    private int totalPendientes;
    private int generadoTotal;
    private long ventanaInicioNanos;
    private long proximoSpawnNanos;
    private Coordenada coordenada;
    private Tamano tamano;

    public Spawn() {
        this(LIMITE_TOTAL);
    }

    public Spawn(int totalPendientes) {
        this.coordenada = new Coordenada(0,0);
        this.tamano = TAMANO;
        this.ventanaInicioNanos = 0L;
        this.random = new Random();
        this.fabricasEnemigos = List.of(
                new TanqueBasicoFactory(),
                new TanqueRapidoFactory(),
                new TanquePotenteFactory(),
                new TanqueBlindadoFactory()
        );
        if(totalPendientes > LIMITE_TOTAL) {
            this.totalPendientes = LIMITE_TOTAL;
        } else {
            this.totalPendientes = totalPendientes;
        }
        this.generadoTotal = 0;
        this.proximoSpawnNanos = -1L;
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

    private TanqueBridge crearEnemigo(Coordenada spawnCoord) {
        TanqueFactory fabrica = fabricasEnemigos.get(random.nextInt(fabricasEnemigos.size()));
        Coordenada coord = new Coordenada(spawnCoord.getX(), spawnCoord.getY());
        return fabrica.crear(coord);
    }

    private Coordenada coordEnBordeSuperior() {
        int anchoMapa = 800;
        int anchoTanque = TanqueBridge.TAMANO.getAncho();
        int borde = anchoMapa - anchoTanque;
        int x = random.nextInt(borde + 1);
        int y = 0;
        return new Coordenada(x, y);
    }

    private long sortearIntervaloSpawnNanos() {
        int rango = MAX_INTERVALO_SPAWN_MS - MIN_INTERVALO_SPAWN_MS;
        int ms = MIN_INTERVALO_SPAWN_MS + (rango <= 0 ? 0 : random.nextInt(rango + 1));
        return ms * 1_000_000L;
    }

    private void programarProximoSpawn(long desdeNanos) {
        if (!tienePendientes()) {
            proximoSpawnNanos = Long.MAX_VALUE;
        } else {
            proximoSpawnNanos = desdeNanos + sortearIntervaloSpawnNanos();
        }
    }

    private void spawnear(Tablero tablero) {
        Coordenada coord = coordEnBordeSuperior();
        TanqueBridge enemigo = crearEnemigo(coord);
        tablero.colocar(enemigo);
        generadoTotal++;
    }

    public void tick(Reloj reloj, Tablero tablero) {
        long ahora = reloj.tiempoActualNanos();
        boolean ventana = ventanaActiva(ahora);
        boolean pendientes = tienePendientes();
        if (ventana && pendientes) {
            if (proximoSpawnNanos < 0L) {
                programarProximoSpawn(ahora);
            } else {
                if (ahora >= proximoSpawnNanos) {
                    spawnear(tablero);
                    programarProximoSpawn(ahora);
                }
            }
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
    public Rect delimitar() {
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
