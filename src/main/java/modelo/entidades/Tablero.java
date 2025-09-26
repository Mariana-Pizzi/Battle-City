package modelo.entidades;

import modelo.excepciones.RelojNuloError;
import modelo.interfaces.Actualizable;
import modelo.interfaces.Colocable;
import modelo.interfaces.Entidad;
import modelo.interfaces.Visitor;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class Tablero implements Visitor, Actualizable {
    private Grilla grilla;
    private List<Bloque> bloques;
    private List<TanqueEnemigo> enemigos;
    private List<TanqueJugador> tanques;
    private List<Jugador> jugadores;
    private List<Bala> balas;
    private Base base;
    private Spawn spawn;
    private Intersecciones colisiones;
    private PowerUp powerUpActual;
    private Random random;

    public Tablero() {
        this.grilla = new Grilla();
        this.bloques = new ArrayList<>();
        this.enemigos = new ArrayList<>();
        this.tanques = new ArrayList<>();
        this.jugadores = new ArrayList<>();
        this.balas = new ArrayList<>();
        this.colisiones = new Intersecciones();
        this.powerUpActual = null;
        this.random = new Random();
    }

    public void colocar(Colocable colocable) {
        grilla.conversionCelda(colocable.getCoordenada().getX(), colocable.getCoordenada().getY());
        colocable.colocarEn(this);
    }

    public boolean hayEnemigosVivos() {
        for (var e : enemigos) {
            if (e.estaActivo()) {
                return true;
            }
        }
        return false;
    }

    public boolean haySpawnsPendientes() {
        return false;
        //conectar con Spawn
    }

    public boolean baseDestruida() {
        return base.estaDestruida();
    }

    @Override public void visitarBloque(Bloque b) { bloques.add(b); }
    @Override public void visitarBase(Base b)   { this.base = b; }
    @Override public void visitarSpawn(Spawn s)  { this.spawn = s; }
    @Override public void visitarTanqueEnemigo(TanqueEnemigo te) { enemigos.add(te); }
    @Override public void visitarTanqueJugador(TanqueJugador t) { tanques.add(t); }
    @Override public void visitarBala(Bala b)   { balas.add(b); }

    private void colisionBalaVsBala() {
        for (int i = 0; i < balas.size(); i++) {
            Bala bala = balas.get(i);
            if (bala.estaActivo()) {
                for (int j = i + 1; j < balas.size(); j++) {
                    Bala bala2 = balas.get(j);
                    if(bala2.estaActivo() && colisiones.intersecta(bala, bala2)) {
                        colisiones.resolver(bala, bala2);
                    }
                }
            }
        }
    }

    private void colisionBalaVsBloque() {
        for (Bala bala : balas) {
            if(bala.estaActivo()) {
                for (Bloque bloque : bloques) {
                    if (bala.estaActivo() && colisiones.intersecta(bala, bloque)) {
                        colisiones.resolver(bala, bloque);
                    }
                }
            }
        }
    }

    private void colisionBalaVsEnemigo() {
        for (Bala bala : balas) {
            if (bala.estaActivo()) {
                for (TanqueEnemigo e : enemigos) {
                    if (bala.estaActivo() && e.estaActivo() && colisiones.intersecta(bala, e)) {
                        boolean estabaActivo = e.estaActivo();
                        colisiones.resolver(bala, e);
                        if (estabaActivo && !e.estaActivo()) {
                            intentarDropearPowerUp(e, true);
                        }
                    }
                }
            }
        }
    }

    private void colisionBalaVsJugador() {
        for (Bala bala : balas) {
            if (bala.estaActivo()) {
                for (TanqueJugador tanque : tanques) {
                    if (bala.estaActivo() && tanque.estaActivo() && colisiones.intersecta(bala, tanque)) {
                        colisiones.resolver(bala, tanque);
                    }
                }
            }
        }
    }

    private void colisionBalaVsBase() {
        for (Bala bala : balas) {
            if (bala.estaActivo()) {
                if (base != null && colisiones.intersecta(bala, base)) {
                    colisiones.resolver(bala, base);
                }
            }
        }
    }

    private void resolverColisiones () {
        colisionBalaVsBala();
        colisionBalaVsBloque();
        colisionBalaVsEnemigo();
        colisionBalaVsJugador();
        colisionBalaVsBase();
    }

    public void eliminarBalaFuera() {
        Iterator<Bala> balaIt = balas.iterator();
        while (balaIt.hasNext()) {
            Bala b = balaIt.next();
            if (!grilla.entidadDentroDeLimites(b)) {
                b.destruir();
            }
        }
    }

    private void registrarNuevasBalas() {
        for (TanqueEnemigo enemigo : enemigos) {
            Bala bala = enemigo.consumirDisparoPendiente();
            if (bala != null) {
                colocar(bala);
            }
        }

        for (TanqueJugador jugador : tanques) {
            Bala bala = jugador.consumirDisparoPendiente();
            if (bala != null) {
                colocar(bala);
            }
        }
    }

    @Override
    public void actualizar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }

        registrarNuevasBalas();
        colisiones.prepararTick(reloj);
        resolverColisiones();

        for (TanqueJugador tj : tanques) {
            tj.prepararTick(reloj);
        }

        for (TanqueEnemigo e : enemigos) {
            if (e.estaActivo()) {
                e.actualizar(reloj);
            }
        }

        for (Bala b : balas) {
            if (b.estaActivo()) {
                b.actualizar(reloj);
            }
        }

        resolverColisionJugadorConPowerUp(reloj);
        eliminarBalaFuera();
    }

    public void destruirEnemigos() {
        for (TanqueEnemigo enemigo : enemigos) {
            if(enemigo.estaActivo()){
                enemigo.recibirDano(99);
            }
        }
    }

    private PowerUp crearPowerUpAleatorio() {
        Coordenada c = new Coordenada(2, 2);

        int aleatorio = random.nextInt(3);
        return switch (aleatorio) {
            case 0 -> new PowerUpGranada(c);
            case 1 -> new PowerUpCasco(c);
            default -> new PowerUpEstrella(c);
        };
    }

    private void intentarDropearPowerUp(TanqueEnemigo enemigo, boolean estabaActivo) {
        if (powerUpActual == null) {
            if(estabaActivo && !enemigo.estaActivo() && random.nextDouble() < 0.2) {
                powerUpActual = crearPowerUpAleatorio();
            }
        }
    }

    private void resolverColisionJugadorConPowerUp(Reloj reloj) {
        if (powerUpActual != null && powerUpActual.estaActivo()) {
            for (TanqueJugador jugador : tanques) {
                if (jugador.estaActivo()) {
                    if (colisiones.intersecta(powerUpActual, jugador)) {
                        powerUpActual.aplicar(jugador, this, reloj);
                        powerUpActual = null;
                    }
                }
            }
        }
    }
}
