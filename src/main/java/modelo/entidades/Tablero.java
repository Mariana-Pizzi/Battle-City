package modelo.entidades;

import modelo.excepciones.RelojNuloError;
import modelo.interfaces.Actualizable;
import modelo.interfaces.Colocable;
import modelo.interfaces.Visitor;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Tablero implements Visitor, Actualizable {
    public static int ANCHO = 800;
    public static int ALTO = 600;

    private Grilla grilla;
    private List<Bloque> bloques;
    private List<TanqueBridge> enemigos;
    private List<TanqueBridge> jugadores;
    private List<Bala> balas;
    private Base base;
    private Spawn spawn;
    private PowerUp powerUp;
    private RegistroEventos eventos;
    private SistemaColisiones sistemaColisiones;
    private SistemaPowerUps sistemaPowerUps;

    public Tablero() {
        this.grilla = new Grilla();
        this.bloques = new ArrayList<>();
        this.enemigos = new ArrayList<>();
        this.jugadores = new ArrayList<>();
        this.balas = new ArrayList<>();
        this.sistemaPowerUps = new SistemaPowerUps();
        this.sistemaColisiones = new SistemaColisiones(sistemaPowerUps);
    }

    public void colocar(Colocable colocable) {
        grilla.conversionCelda(colocable.getCoordenada().getX(), colocable.getCoordenada().getY());
        colocable.colocarEn(this);
    }

    public boolean hayEnemigosVivos() {
        for (TanqueBridge e : enemigos) {
            if (e.estaActivo()) {
                return true;
            }
        }
        return false;
    }

    public boolean hayJugadoresVivos() {
        for (TanqueBridge j : jugadores) {
            if (j.estaActivo()) {
                return true;
            }
        }
        return false;
    }

    public boolean haySpawnsPendientes() {
        return spawn.tienePendientes();
    }

    public void setRegistroEventos(RegistroEventos eventos) {
        this.eventos = eventos;
        sistemaColisiones.setRegistroEventos(eventos);
        if (base != null) {
            base.setRegistroEventos(eventos);
        }
        for (TanqueBridge enemigo : enemigos) {
            enemigo.setRegistroEventos(eventos);
        }
        for (TanqueBridge jugador : jugadores) {
            jugador.setRegistroEventos(eventos);
        }
    }

    public boolean baseDestruida() {
        return base.estaDestruida();
    }

    @Override
    public void visitarBloque(Bloque b) {
        bloques.add(b);
    }

    @Override
    public void visitarBase(Base b)   {
        this.base = b;
        if (eventos != null) {
            b.setRegistroEventos(eventos);
        }
    }

    @Override
    public void visitarSpawn(Spawn s)  {
        this.spawn = s;
    }

    @Override
    public void visitarTanqueEnemigo(TanqueBridge te) {
        if (eventos != null) {
            te.setRegistroEventos(eventos);
        }
        enemigos.add(te);
    }

    @Override
    public void visitarTanqueJugador(TanqueBridge tj) {
        if (eventos != null) {
            tj.setRegistroEventos(eventos);
        }
        jugadores.add(tj);
    }

    @Override
    public void visitarBala(Bala b)   {
        if (eventos != null) {
            eventos.registrar(EventoSonido.DISPARO);
        }
        balas.add(b);
    }

    @Override
    public void visitarPowerUp(PowerUp pu) {
        this.powerUp = pu;
    }

    public void eliminarBalaFuera() {
        Iterator<Bala> balaIt = balas.iterator();
        while (balaIt.hasNext()) {
            Bala b = balaIt.next();
            if (!grilla.entidadDentroDeLimites(b)) {
                b.destruir();
                balaIt.remove();
            }
        }
    }

    private void registrarNuevasBalas() {
        for (TanqueBridge enemigo : enemigos) {
            Bala bala = enemigo.consumirDisparoPendiente();
            if (bala != null) {
                colocar(bala);
            }
        }

        for (TanqueBridge jugador : jugadores) {
            Bala bala = jugador.consumirDisparoPendiente();
            if (bala != null) {
                colocar(bala);
            }
        }
    }

    public boolean dentroDeLimites(Rect rect) {
        return grilla.entidadDentroDeLimites(rect);
    }

    @Override
    public void actualizar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }

        sistemaColisiones.prepararTick(reloj);

        for (TanqueBridge tj : jugadores) {
            if (tj.estaActivo()) {
                tj.actualizar(reloj);
            }
        }

        for (TanqueBridge e : enemigos) {
            if (e.estaActivo()) {
                e.actualizar(reloj);
            }
        }

        registrarNuevasBalas();
        for (Bala b : balas) {
            if (b.estaActivo()) {
                b.actualizar(reloj);
            }
        }

        sistemaColisiones.resolverColisiones(this, reloj);
        eliminarBalaFuera();
    }

    public void destruirEnemigos() {
        for (TanqueBridge enemigo : enemigos) {
            if(enemigo.estaActivo()){
                enemigo.recibirDano(99);
            }
        }
    }

    public List<Bala> getBalas() {
        return balas;
    }

    public List<Bloque> getBloques() {
        return bloques;
    }

    public List<TanqueBridge> getEnemigos() {
        return enemigos;
    }

    public List<TanqueBridge> getTanquesJugadores() {
        return jugadores;
    }

    public Base getBase() {
        return base;
    }

    public PowerUp getPowerUp() {
        PowerUp powerUp = sistemaPowerUps.getPowerUpActual();
        if(powerUp == null || !powerUp.estaActivo()) {
            return null;
        }
        return powerUp;
    }
}
